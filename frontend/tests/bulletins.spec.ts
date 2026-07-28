import { expect, test } from "@playwright/test";

test("loads bulletins without browser errors", async ({ page }) => {
  const pageErrors: string[] = [];
  let apiRequested = false;

  page.on("pageerror", (error) => {
    pageErrors.push(error.message);
  });

  await page.route("**/api/bulletins*", async (route) => {
    apiRequested = true;
    await route.fulfill({
      contentType: "application/json",
      body: JSON.stringify({
        data: [
          {
            id: 1,
            title: "Runtime smoke bulletin",
            description: "Rendered by the production frontend bundle.",
            state: "PUBLISHED",
            contact: "smoke@example.com",
            price: 100,
          },
        ],
        total: 1,
      }),
    });
  });

  await page.goto("/#/bulletins");

  await expect(page.getByText("Runtime smoke bulletin")).toBeVisible();
  expect(apiRequested).toBe(true);
  expect(pageErrors).toEqual([]);
});
