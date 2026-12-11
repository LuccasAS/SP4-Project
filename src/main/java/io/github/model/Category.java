package io.github.model;

public enum Category {
    ALL_CATEGORIES("All categories", 0),
    GENERAL_KNOWLEDGE("General Knowledge", 9),
    ENTERTAINMENT_BOOKS("Entertainment: Books", 10),
    ENTERTAINMENT_FILM("Entertainment: Film", 11),
    ENTERTAINMENT_MUSIC("Entertainment: Music", 12),
    ENTERTAINMENT_TELEVISION("Entertainment: Television", 14),
    ENTERTAINMENT_VIDEO_GAMES("Entertainment: Video Games", 15),
    ENTERTAINMENT_BOARD_GAMES("Entertainment: Board Games", 16),
    SCIENCE_AND_NATURE("Science & Nature", 17),
    SCIENCE_COMPUTERS("Science: Computers", 18),
    SCIENCE_MATHEMATICS("Science: Mathematics", 19),
    SPORTS("Sports", 21),
    GEOGRAPHY("Geography", 22),
    HISTORY("History", 23),
    ANIMALS("Animals", 27),
    VEHICLES("Vehicles", 28),
    ENTERTAINMENT_COMICS("Entertainment: Comics", 29),
    SCIENCE_GADGETS("Science: Gadgets", 30),
    ENTERTAINMENT_JAPANESE_ANIME_AND_MANGA("Entertainment: Japanese Anime & Manga", 31),
    ENTERTAINMENT_CARTOON_AND_ANIMATIONS("Entertainment: Cartoon & Animations", 32);

    private final String name;
    private final int id;

    Category(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return name;
    }
}