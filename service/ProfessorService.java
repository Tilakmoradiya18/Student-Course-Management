package student_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import student_management.Professor;
import student_management.repository.ProfessorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public List<Professor> getAllProfessors() {
        return professorRepository.findAll();
    }

   
    public Optional<Professor> getProfessorById(Long id) {
        return professorRepository.findById(id);
    }

    
    public Professor saveProfessor(Professor professor) {
        return professorRepository.save(professor);
    }
    

    public Professor updateProfessor(Long id, Professor updatedProfessor) {
        Optional<Professor> existingProfessor = professorRepository.findById(id);
        if (existingProfessor.isPresent()) {
            Professor professor = existingProfessor.get();
            professor.setFirstName(updatedProfessor.getFirstName());
            professor.setLastName(updatedProfessor.getLastName());
            professor.setEmail(updatedProfessor.getEmail());
            return professorRepository.save(professor);
        }
        return null;
    }


    public void deleteProfessor(Long id) {
        professorRepository.deleteById(id);
    }
}
