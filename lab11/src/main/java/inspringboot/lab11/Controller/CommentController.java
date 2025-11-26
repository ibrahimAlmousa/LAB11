package inspringboot.lab11.Controller;

import inspringboot.lab11.ApiResponse.ApiResponse;
import inspringboot.lab11.Model.Comment;
import inspringboot.lab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getComments() {
        return ResponseEntity.status(200).body(commentService.getComments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id,
                                           @RequestBody @Valid Comment comment,
                                           Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (commentService.updateComment(id, comment))
            return ResponseEntity.status(200).body(new ApiResponse("update successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("comment not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer id) {
        if (commentService.deleteComment(id))
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("comment not found"));
    }

    @GetMapping("/number-of-comment/{postID}")
    public ResponseEntity<?> getNumberOfCommentForPost(@PathVariable Integer postID){
        return ResponseEntity.status(200).body(commentService.getNumberOfCommentForPost(postID));
    }
}
