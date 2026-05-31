import './ErrorMessage.css';

interface ErrorMessageProps {
  message: string;
  onDismiss?: () => void;
}

export const ErrorMessage = ({ message, onDismiss }: ErrorMessageProps) => {
  return (
    <div className="error-message">
      <span className="error-icon">⚠️</span>
      <div className="error-content">
        <p className="error-text">{message}</p>
      </div>
      {onDismiss && (
        <button className="error-close" onClick={onDismiss}>
          ✕
        </button>
      )}
    </div>
  );
};
