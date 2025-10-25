public class User {
    @JsonField(name = "id")
    private int id;

    @JsonField(name = "full_name")
    private String name;

    // одно поле не пометим аннотацией, его сериализатор проигнорирует)
    private String comment;


    public User(int id, String name, String comment) {
        this.id = id;
        this.name = name;
        this.comment = comment;
    }
}
