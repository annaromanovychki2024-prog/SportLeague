"""Custom exceptions for the sports league package."""


class SportLeagueError(Exception):
    """Base exception for sports league errors."""


class DataValidationError(SportLeagueError):
    """Raised when input data is invalid."""
