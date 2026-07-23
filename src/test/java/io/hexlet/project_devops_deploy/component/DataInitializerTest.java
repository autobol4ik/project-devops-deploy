package io.hexlet.project_devops_deploy.component;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.hexlet.project_devops_deploy.model.Bulletin;
import io.hexlet.project_devops_deploy.repository.BulletinRepository;
import io.hexlet.project_devops_deploy.storage.ImageStorageService;
import io.hexlet.project_devops_deploy.storage.StorageException;
import io.hexlet.project_devops_deploy.util.ModelGenerator;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.multipart.MultipartFile;

class DataInitializerTest {

    @Test
    void seedsBulletinsWhenImageStorageIsUnavailable() {
        BulletinRepository repository = mock(BulletinRepository.class);
        ModelGenerator modelGenerator = mock(ModelGenerator.class);
        ImageStorageService imageStorageService = mock(ImageStorageService.class);

        when(repository.count()).thenReturn(0L);
        when(modelGenerator.generateBulletin()).thenAnswer(ignored -> {
            Bulletin bulletin = new Bulletin();
            bulletin.setImageKey("not-uploaded.jpg");
            return bulletin;
        });
        when(imageStorageService.upload(anyString(), any(MultipartFile.class)))
                .thenThrow(new StorageException("storage unavailable"));

        DataInitializer initializer = new DataInitializer(repository, modelGenerator, imageStorageService);
        initializer.loadResources();
        initializer.run(null);

        ArgumentCaptor<Bulletin> savedBulletins = ArgumentCaptor.forClass(Bulletin.class);
        verify(repository, times(10)).save(savedBulletins.capture());
        savedBulletins.getAllValues().forEach(bulletin -> assertNull(bulletin.getImageKey()));
    }
}
