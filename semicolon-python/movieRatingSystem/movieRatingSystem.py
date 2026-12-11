users_movie_database = {}

def add_movie(any_movie_name):
    users_movie_database[any_movie_name] =  {}

def add_rating(any_movie_name, any_rating):
        users_movie_database[any_movie_name]["ratings"].append(any_rating)
    




while True:
    system_display_menu = """
        Welcome to Wisdoms Movie Rating System

        1. Add a Movie
        2. Rate a Movie
        3. View Average Ratings
        4. View all movies
        0. Exit
    """

    user_choice = input(f"{system_display_menu}\nEnter Option: ")

    match user_choice:
        case "1":
            users_movie_name = input("Enter a name of a movie: ")
            add_movie(users_movie_name)
            users_movie_database[users_movie_name] = {"ratings": []}
            print("Movie Added Successfully")
 

        case "2":

            print("These are the movies available for rating:")
            print(users_movie_database.keys(), sep="\n")

            users_movie_name = input("Enter the name of the movie you want to rate: ")
            user_rating = input("Enter your rating for the movie: ")
            #if users_movie_name not in users_movie_database:
                #print("Movie not found.")
                #continue

            add_rating(users_movie_name, float(user_rating))
            print("Rating Added Successfully")
            

        case "3":

            print("Average ratings:")
            #for movie_name, ratings in users_movie_database.items():
                #average = get_average_rating(movie_name)
                #print(f"{movie_name}: {average:.2f}")
        case "4":
            print(users_movie_database.keys())

        case "0":
            print("Exiting the application. Goodbye!")
            break

        case _:
            print("Invalid input")




