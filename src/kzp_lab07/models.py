"""Data models for the sports league."""

from dataclasses import dataclass


class Match:
    """Base class representing a sports match."""

    def __init__(
        self,
        home: str,
        away: str,
        date: str,
        home_score: int,
        away_score: int,
        round_number: int,
    ):
        self.home = home
        self.away = away
        self.date = date
        self.home_score = home_score
        self.away_score = away_score
        self.round_number = round_number

    @property
    def home(self) -> str:
        return self._home

    @home.setter
    def home(self, value: str) -> None:
        if not isinstance(value, str) or not value.strip():
            raise ValueError("Назва домашньої команди не може бути порожньою")
        self._home = value.strip()

    @property
    def away(self) -> str:
        return self._away

    @away.setter
    def away(self, value: str) -> None:
        if not isinstance(value, str) or not value.strip():
            raise ValueError("Назва гостьової команди не може бути порожньою")
        self._away = value.strip()

    @property
    def home_score(self) -> int:
        return self._home_score

    @home_score.setter
    def home_score(self, value: int) -> None:
        if not isinstance(value, int) or value < 0:
            raise ValueError("Рахунок має бути невід'ємним цілим числом")
        self._home_score = value

    @property
    def away_score(self) -> int:
        return self._away_score

    @away_score.setter
    def away_score(self, value: int) -> None:
        if not isinstance(value, int) or value < 0:
            raise ValueError("Рахунок має бути невід'ємним цілим числом")
        self._away_score = value

    @property
    def date(self) -> str:
        return self._date

    @date.setter
    def date(self, value: str) -> None:
        if not isinstance(value, str) or not value.strip():
            raise ValueError("Дата не може бути порожньою")
        self._date = value.strip()

    @property
    def round_number(self) -> int:
        return self._round_number

    @round_number.setter
    def round_number(self, value: int) -> None:
        if not isinstance(value, int) or value < 1:
            raise ValueError("Номер туру має бути додатним цілим числом")
        self._round_number = value

    def points(self) -> tuple[int, int]:
        """Return points for home and away teams."""
        raise NotImplementedError("Підклас має реалізувати points()")

    def key(self) -> tuple:
        """Return a key used for sorting matches."""
        return self.date, self.round_number, self.home, self.away

    def __str__(self) -> str:
        return (
            f"{self.home} {self.home_score}:{self.away_score} "
            f"{self.away} ({self.date}, тур {self.round_number})"
        )

    def __repr__(self) -> str:
        return (
            f"{self.__class__.__name__}("
            f"{self.home!r}, {self.away!r}, {self.date!r}, "
            f"{self.home_score}, {self.away_score}, {self.round_number})"
        )

    def __eq__(self, other: object) -> bool:
        if not isinstance(other, Match):
            return NotImplemented
        return (
            self.home,
            self.away,
            self.date,
            self.home_score,
            self.away_score,
            self.round_number,
        ) == (
            other.home,
            other.away,
            other.date,
            other.home_score,
            other.away_score,
            other.round_number,
        )


class GroupMatch(Match):
    """Match played in the group stage."""

    def points(self) -> tuple[int, int]:
        if self.home_score > self.away_score:
            return 3, 0
        if self.home_score < self.away_score:
            return 0, 3
        return 1, 1


class PlayoffMatch(Match):
    """Match played in the playoff stage."""

    def points(self) -> tuple[int, int]:
        if self.home_score > self.away_score:
            return 2, 0
        if self.home_score < self.away_score:
            return 0, 2
        return 1, 1


@dataclass(frozen=True)
class LeagueSummary:
    """Immutable summary of league statistics."""

    match_count: int
    total_goals: int
    max_goal_difference: int
    unique_teams: int
