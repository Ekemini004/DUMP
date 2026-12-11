import unittest
import movieRatingSystem

class TestMovieRatingSystem(unittest.TestCase):

    def test_when_a_movie_is_added_it_exists_in_the_database(self):
        users_movie_database = {} 
        movieRatingSystem.add_movie("Tele and Zikora")
        self.assertIn("Tele and Zikora", users_movie_database)

    def test_when_a_movie_is_rated_the_rating_is_added_to_the_database(self):
        users_movie_database = {}
        movieRatingSystem.add_movie("Tele and Zikora")
        movieRatingSystem.users_movie_database["Tele and Zikora"]["ratings"] = []
        movieRatingSystem.users_movie_database["Tele and Zikora"]["ratings"].append(4.0)
        self.assertIn(4.0, movieRatingSystem.users_movie_database["Tele and Zikora"]["ratings"])

    