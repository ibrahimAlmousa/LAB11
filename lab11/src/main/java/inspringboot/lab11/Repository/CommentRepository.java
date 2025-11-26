package inspringboot.lab11.Repository;

import inspringboot.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    Comment findCommentById(Integer id);

    @Query("select count(c) from Comment c where c.postID = :id")
    Integer findNumberOfCommentForPost(Integer id);
}
