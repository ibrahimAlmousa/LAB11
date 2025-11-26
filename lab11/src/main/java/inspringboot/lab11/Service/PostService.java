package inspringboot.lab11.Service;

import inspringboot.lab11.Model.Post;
import inspringboot.lab11.Repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public List<Post> getPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post) {
        post.setPublishDate(LocalDate.now());
        postRepository.save(post);
    }

    public Boolean updatePost(Integer id, Post post) {
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null)
            return false;

        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        oldPost.setCategoryID(post.getCategoryID());
        oldPost.setUserID(post.getUserID());

        postRepository.save(oldPost);
        return true;
    }

    public Boolean deletePost(Integer id) {
        Post post = postRepository.findPostById(id);
        if (post == null)
            return false;

        postRepository.delete(post);
        return true;
    }

    public List<Post> getByTitle(String title){
        return postRepository.findPostByTitle(title);
    }

    public List<Post> getPostBtWord(String word){
        return postRepository.findPostByWord(word);
    }

    public List<Post> getPostSortedByDate(){
        return postRepository.sortByDate();
    }

    public List<Post> getPostSortedByDateDesc(){
        return postRepository.sortByDateDesc();
    }

    public List<Post> getPostsSortedByCategoryName(String name){
        return postRepository.sortPostInCategory(name);
    }

    public List<Post> searchPostsByWordSorted(String word){
        return postRepository.searchPostsByWordSorted(word);
    }


}
