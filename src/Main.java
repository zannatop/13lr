interface Product{
    public void Name(String name);
    public void Price(int price);
    public void Rating(String rating);
}

class Vegetable implements Product{
    public String Name;
    public int PriceVeg;
    public  String RatVeg;

    Vegetable(String name, int price, String rating){
        this.Name = name;
        this.PriceVeg = price;
        this.RatVeg = rating;
    }

    public void Name(String name) {
        this.Name = name;
        System.out.println(name);
    }

    public void Price(int price) {
        this.PriceVeg = price;
        System.out.println("Стоимость: " + price);
    }

    public void Rating(String rating) {
        this.RatVeg = rating;
        System.out.println("Райтинг продукта: " + rating);
    }

    public void Display(){
        System.out.println(Name + " стоит " + PriceVeg + ". Его рейтинг: " + RatVeg);
    }
}

class Furniture implements Product{
    public String Name;
    public int PriceFur;
    public  String RatFur;

    Furniture(String name, int price, String rating){
        this.Name = name;
        this.PriceFur = price;
        this.RatFur = rating;
    }

    public void Name(String name) {
        this.Name = name;
        System.out.println(name);
    }

    public void Price(int price) {
        this.PriceFur = price;
        System.out.println("Стоимость: " + price);
    }

    public void Rating(String rating) {
        this.RatFur = rating;
        System.out.println("Райтинг продукта: " + rating);
    }

    public void Display(){
        System.out.println(Name + " стоит " + PriceFur + ". Его рейтинг: " + RatFur);
    }
}

class Clothes implements Product{
    public String Name;
    public int PriceClo;
    public  String RatClo;

    Clothes(String name, int price, String rating){
        this.Name = name;
        this.PriceClo = price;
        this.RatClo = rating;
    }

    public void Name(String name) {
        this.Name = name;
        System.out.println(name);
    }

    public void Price(int price) {
        this.PriceClo = price;
        System.out.println("Стоимость: " + price);
    }

    public void Rating(String rating) {
        this.RatClo = rating;
        System.out.println("Райтинг продукта: " + rating);
    }

    public void Display(){
        System.out.println(Name + " стоит " + PriceClo + ". Его рейтинг: " + RatClo);
    }
}

interface User{
    public void Login(String login);
    public void Password(String pass);
}

class Worker implements User{
    public String Name;
    public String Login;
    public String Password;

    Worker(String name, String log, String pass){
        this.Name = name;
        this.Login = log;
        this.Password = pass;
    }

    public void Login(String login) {
        this.Login = login;
        System.out.println("Ваш логин: " + login);
    }

    public void Password(String pass) {
        this.Password = pass;
        System.out.println("Ваш пароль: " + pass);
    }

    public void Display(){
        System.out.println(Name + ". Ваш логин: " + Login + ". Ваш пароль: " + Password);
    }
}

class Student implements User{
    public String Name;
    public String Login;
    public String Password;

    Student(String name, String log, String pass){
        this.Name = name;
        this.Login = log;
        this.Password = pass;
    }

    public void Login(String login) {
        this.Login = login;
        System.out.println("Ваш логин: " + login);
    }

    public void Password(String pass) {
        this.Password = pass;
        System.out.println("Ваш пароль: " + pass);
    }

    public void Display(){
        System.out.println(Name + ". Ваш логин: " + Login + ". Ваш пароль: " + Password);
    }
}

class Passenger implements User{
    public String Name;
    public String Login;
    public String Password;

    Passenger(String name, String log, String pass){
        this.Name = name;
        this.Login = log;
        this.Password = pass;
    }

    public void Login(String login) {
        this.Login = login;
        System.out.println("Ваш логин: " + login);
    }

    public void Password(String pass) {
        this.Password = pass;
        System.out.println("Ваш пароль: " + pass);
    }

    public void Display(){
        System.out.println(Name + ". Ваш логин: " + Login + ". Ваш пароль: " + Password);
    }
}

class Pokupka implements User, Product{
    public String NameUs;
    public String NamePr;

    Pokupka(String nameus, String namepr){
        this.NamePr = namepr;
        this.NameUs = nameus;
    }

    public void Password(String pass) {
        System.out.println("КУКУ");
    }

    public void Login(String login) {
        System.out.println("ТУТУ");
    }

    public void Name(String name) {
        System.out.println("ЛЯЛЯ");
    }

    public void Price(int price) {
        System.out.println("ЧАЧА");
    }

    public void Rating(String rating) {
        System.out.println("ОПОП");
    }

    public void Pokupau(){
        System.out.println(NameUs + " купил " + NamePr);
    }
}

public class Main {
    public static void main(String[] args) {
        Vegetable pomidor = new Vegetable("Морковь", 150, "4.6");
        Furniture stul = new Furniture("Стул деревянный", 5000, "4.9");
        Clothes kofta = new Clothes("Кофта", 2500, "4.8");

        Worker proger = new Worker("Александра", "4567", "08672415");
        Student student = new Student("Матвей", "8907", "8628495--4636278");
        Passenger passenger = new Passenger("Андрей", "8945", "6552=5728!");

        Pokupka pokupka = new Pokupka("Александра", "Стул деревянный");

        pomidor.Display();
        stul.Display();
        kofta.Display();

        proger.Display();
        student.Display();
        passenger.Display();

        pokupka.Pokupau();
    }
}