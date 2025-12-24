
package com.codequest.codequest.repository;

import com.codequest.codequest.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCode(String code);
}
