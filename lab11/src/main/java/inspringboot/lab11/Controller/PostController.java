package inspringboot.lab11.Controller;

import inspringboot.lab11.ApiResponse.ApiResponse;
import inspringboot.lab11.Model.Post;
import inspringboot.lab11.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/post")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPosts() {
        return ResponseEntity.status(200).body(postService.getPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id,
                                        @RequestBody @Valid Post post,
                                        Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (postService.updatePost(id, post))
            return ResponseEntity.status(200).body(new ApiResponse("update successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("post not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer id) {
        if (postService.deletePost(id))
            return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));

        return ResponseEntity.status(400).body(new ApiResponse("post not found"));
    }

    @GetMapping("/get-by-word/{word}")
    public ResponseEntity<?> getPostByWord(@PathVariable String word){
        return  ResponseEntity.status(200).body(postService.getPostBtWord(word));
    }

    @GetMapping("/get-by-title/{title}")
    public ResponseEntity<?> getPostByTitle(@PathVariable String title){
        return ResponseEntity.status(200).body(postService.getByTitle(title));
    }

    @GetMapping("/sort-date/asc")
    public ResponseEntity<?> sortPostsAsc() {
        return ResponseEntity.status(200).body(postService.getPostSortedByDate());
    }

    @GetMapping("/sort-date/desc")
    public ResponseEntity<?> sortPostsDesc() {
        return ResponseEntity.status(200).body(postService.getPostSortedByDateDesc());
    }

    @GetMapping("/by-category-name-sorted/{name}")
    public ResponseEntity<?> getPostsSortedByCategoryName(@PathVariable String name){
        return ResponseEntity.status(200).body(postService.getPostsSortedByCategoryName(name));
    }


    @GetMapping("/search-sorted/{word}")
    public ResponseEntity<?> searchSorted(@PathVariable String word){
        return ResponseEntity.status(200).body(postService.searchPostsByWordSorted(word));
    }


}
