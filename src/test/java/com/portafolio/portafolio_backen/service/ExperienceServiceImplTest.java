package com.portafolio.portafolio_backen.service;

import com.portafolio.portafolio_backen.exception.ValidationException;
import com.portafolio.portafolio_backen.model.Experience;
import com.portafolio.portafolio_backen.repository.IExperienceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExperienceServiceImplTest {

    @Mock
    private IExperienceRepository experienceRepository;

    @Mock
    private Validator validator;

    @InjectMocks
    private ExperienceServiceImpl experienceServiceImpl;

    @Test
    void testFindAllReturnListOfExperience() {
        //Arrange
        List<Experience> mockExperience = Arrays.asList(new Experience(), new Experience());
        when(experienceRepository.findAll()).thenReturn(mockExperience);
        //Action
        List<Experience> experienceList = experienceServiceImpl.findAll();

        //Assert
        assertNotNull(experienceList);
        assertEquals(2, experienceList.size());
        verify(experienceRepository, times(1)).findAll();
    }

    @Test
    void testFindByIdReturnExperienceWhenFound() {
        //Arrange
        Long id = 1L;
        Experience experienceMock = new Experience();
        when(experienceRepository.findId(id)).thenReturn(Optional.of(experienceMock));

        //Action
        Optional<Experience> experienceOptional = experienceServiceImpl.findId(id);

        //Assert
        assertTrue(experienceOptional.isPresent());
        assertEquals(experienceMock, experienceOptional.get());
        verify(experienceRepository, times(1)).findId(id);
    }

    @Test
    void testSaveExperienceThrowsExceptionWhenInvalidId() {
        //Arrange
        Experience experienceInvalid = new Experience();

        //Action
        doAnswer(invocationOnMock -> {
            BindingResult result = invocationOnMock.getArgument(1);
            result.rejectValue("jobTitle", "NotBlanck", "El titulo de trabajo no puede ir vacio");
            return null;
        }).when(validator).validate(any(Experience.class), any(BindingResult.class));

        //Assert
        assertThrows(ValidationException.class, () -> experienceServiceImpl.save(experienceInvalid));
    }

    @Test
    void testSaveExperiencePersistedWhenValid() {

        // Arrange
        Experience experienceValid = new Experience(
                1L,
                "Dev",
                "IBM",
                LocalDate.of(2026, 12, 12),
                LocalDate.of(2027, 5, 22),
                "Dev Java",
                1L
        );

        doAnswer(invocationOnMock -> null)
                .when(validator)
                .validate(any(Experience.class), any(BindingResult.class));

        when(experienceRepository.save(experienceValid))
                .thenReturn(experienceValid);


        // Action
        Experience experienceResult = experienceServiceImpl.save(experienceValid);


        // Assert
        assertEquals(experienceValid, experienceResult);

        verify(validator, times(1))
                .validate(any(Experience.class), any(BindingResult.class));

        verify(experienceRepository, times(1))
                .save(experienceValid);
    }
}
