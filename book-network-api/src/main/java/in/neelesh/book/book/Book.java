package in.neelesh.book.book;

import java.beans.Transient;
import java.util.List;

import in.neelesh.book.common.BaseEntity;
import in.neelesh.book.feedback.Feedback;
import in.neelesh.book.history.BookTransactionHistory;
import in.neelesh.book.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book extends BaseEntity {

	private String title;
	private String authorName;
	private String isbn;
	private String synopsis;
	private String bookCover;
	private boolean archived;
	private boolean shareable;

	@ManyToOne
	@JoinColumn(name = "owner_id")
	private User owner;

	@OneToMany(mappedBy = "book")
	private List<Feedback> feedbacks;

	@OneToMany(mappedBy = "book")
	private List<BookTransactionHistory> histories;

	@Transient
	public double getRate() {
		if (feedbacks == null || feedbacks.isEmpty()) {
			return 0.0;
		}

		var rate = this.feedbacks.stream().mapToDouble(Feedback::getNote).average().orElse(0.0);
		double roundedrate = Math.round(rate * 10.0) / 10.0;
		return roundedrate;
	}

}
