package inspringboot.lab11.Repository;

import inspringboot.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepository extends JpaRepository<Post,Integer> {

    Post findPostById(Integer id);

    List<Post> findPostByTitle(String title);

    @Query("select p from Post p where p.content like concat('%', :word, '%')")
    List<Post> findPostByWord(String word);

    @Query("select p from Post p order by p.publishDate asc")
    List<Post> sortByDate();

    @Query("select p from Post p order by p.publishDate desc")
    List<Post> sortByDateDesc();

    @Query("select p from Post p where p.categoryID = (select c.id from Category c where c.name = ?1)")
    List<Post> sortPostInCategory(String categoryName);

    @Query("select p from Post p where lower(p.content) like lower(concat('%', :word, '%')) order by length(p.title) desc")
    List<Post> searchPostsByWordSorted(String word);




}
