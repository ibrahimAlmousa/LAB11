package inspringboot.lab11.Service;

import inspringboot.lab11.Model.Comment;
import inspringboot.lab11.Repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<Comment> getComments() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment) {
        comment.setCommentDate(LocalDate.now());
        commentRepository.save(comment);
    }

    public Boolean updateComment(Integer id, Comment comment) {
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null)
            return false;

        oldComment.setContent(comment.getContent());
        oldComment.setUserID(comment.getUserID());
        oldComment.setPostID(comment.getPostID());

        commentRepository.save(oldComment);
        return true;
    }

    public Boolean deleteComment(Integer id) {
        Comment comment = commentRepository.findCommentById(id);
        if (comment == null)
            return false;

        commentRepository.delete(comment);
        return true;
    }


    public Integer getNumberOfCommentForPost(Integer id){
        return commentRepository.findNumberOfCommentForPost(id);
    }
}
