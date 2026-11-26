
package kh.edu.istad.database.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "videos")
public class Video {

    @Id
    private Integer id;

    private String duration;

    @Column(name = "is_deleted")
    private Boolean deleted;

    @Column(name = "is_published")
    private Boolean published;

    private String slug;

    private String thumbnail;

    private String title;

    private String youtube;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "video")
    private List<Comment> comments = new ArrayList<>();
}
