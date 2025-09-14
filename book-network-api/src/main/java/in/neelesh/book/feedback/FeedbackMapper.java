package in.neelesh.book.feedback;

import java.util.Objects;

import org.springframework.stereotype.Service;

import in.neelesh.book.book.Book;
import jakarta.validation.Valid;

@Service
public class FeedbackMapper {

	public Feedback toFeedback(@Valid FeedbackRequest feedbackRequest) {
		return Feedback.builder().note(feedbackRequest.note()).comment(feedbackRequest.comment())
				.book(Book.builder().id(feedbackRequest.bookId()).shareable(false).archived(false).build()).build();
	}

	public FeedbackResponse toFeedbackResponse(Feedback feedback, Integer id) {
		return FeedbackResponse.builder().note(feedback.getNote()).comment(feedback.getComment())
				.ownFeedback(Objects.equals(feedback.getCreatedBy(), id)).build();
	}

}
