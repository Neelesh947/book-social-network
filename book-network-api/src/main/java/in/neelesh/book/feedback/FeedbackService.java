package in.neelesh.book.feedback;

import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import in.neelesh.book.book.Book;
import in.neelesh.book.book.BookRepository;
import in.neelesh.book.common.PageResponse;
import in.neelesh.book.exception.OperationNotPermittedException;
import in.neelesh.book.user.User;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackService {

	private final FeedbackRepository feedbackRepository;
	private final BookRepository bookRepository;
	private final FeedbackMapper feedbackMapper;

	public Integer save(@Valid FeedbackRequest feedbackRequest, Authentication connectedUser) {
		Book book = bookRepository.findById(feedbackRequest.bookId())
				.orElseThrow(() -> new EntityNotFoundException("No book found with ID:: " + feedbackRequest.bookId()));
		if (book.isArchived() || !book.isShareable()) {
			throw new OperationNotPermittedException(
					"You cannot give a feedback for and archived or not shareable book");
		}
		User user = ((User) connectedUser.getPrincipal());
		if (Objects.equals(book.getOwner().getId(), user.getId())) {
			throw new OperationNotPermittedException("You cannot give feedback to your own book");
		}
		Feedback feedback = feedbackMapper.toFeedback(feedbackRequest);
		return feedbackRepository.save(feedback).getId();
	}

	@Transactional
	public PageResponse<FeedbackResponse> findAllFeedbacksByBook(Integer bookId, int page, int size,
			Authentication connectedUser) {
		Pageable pageable = PageRequest.of(page, size);
		User user = ((User) connectedUser.getPrincipal());
		Page<Feedback> feedbacks = feedbackRepository.findAllByBookId(bookId, pageable);
		List<FeedbackResponse> feedbackResponses = feedbacks.stream()
				.map(f -> feedbackMapper.toFeedbackResponse(f, user.getId())).toList();
		return new PageResponse<>(feedbackResponses, feedbacks.getNumber(), feedbacks.getSize(),
				feedbacks.getTotalElements(), feedbacks.getTotalPages(), feedbacks.isFirst(), feedbacks.isLast());
	}

}
