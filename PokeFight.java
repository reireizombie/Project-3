// reilly
// project 3
// cs1720
// i AM a f@#$ing programmer!

// hope you guys like it, it was very fun to make!

// NOTE Pokemon.java is a class that is needed to run this code!

// anyways, great class, great projects

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Random;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;


public class PokeFight{
    
    public static String randomPokemon() {
        Random random = new Random();
        int min = 1;
        int max = 10;

        int randomPoke = random.nextInt(max - min + 1) + min;
        
        if (randomPoke == 1) {
            return "pikachu";
        } else if (randomPoke == 2) {
            return "wooper";
        } else if (randomPoke == 3) {
            return "mew";
        } else if (randomPoke == 4) {
            return "charmander"; 
        } else if (randomPoke == 5) {
            return "haunter";
        } else if (randomPoke == 6) {
            return "delibird";
        } else if (randomPoke == 7) {
            return "blastoise";
        } else if (randomPoke == 8) {
            return "snorlax";
        } else if (randomPoke == 9) {
            return "poliwhirl";
        } else if (randomPoke == 10) {
            return "electrike";
        }

        return "this is here so this will work, java for the win";
    }

    public static int getAttack (String pokeInput) throws Exception {
        String urlString = "https://pokeapi.co/api/v2/pokemon/" + pokeInput;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(urlString)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        
        JSONObject pokeStatGrab = new JSONObject(body);
        JSONArray statsArray = pokeStatGrab.getJSONArray("stats");

        for (int i = 0; i < statsArray.length(); i++) {
            JSONObject statEntry = statsArray.getJSONObject(i);
            JSONObject statInfo = statEntry.getJSONObject("stat");

            if ("attack".equals(statInfo.getString("name"))) {
                int attack = statEntry.getInt("base_stat");
                return attack;
            }
        }
        return 0;

    }

    public static int getHP (String pokeInput) throws Exception {
        String urlString = "https://pokeapi.co/api/v2/pokemon/" + pokeInput;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(urlString)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        
        JSONObject pokeStatGrab = new JSONObject(body);
        JSONArray statsArray = pokeStatGrab.getJSONArray("stats");

        for (int i = 0; i < statsArray.length(); i++) {
            JSONObject statEntry = statsArray.getJSONObject(i);
            JSONObject statInfo = statEntry.getJSONObject("stat");

            if ("hp".equals(statInfo.getString("name"))) {
                int hp = statEntry.getInt("base_stat");
                return hp;
            }
        }
        return 0;

    }

    public static int getWeight (String pokeInput) throws Exception {
        String urlString = "https://pokeapi.co/api/v2/pokemon/" + pokeInput;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(urlString)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        
        JSONObject pokeWeightGrab = new JSONObject(body);
        int weight = pokeWeightGrab.getInt("weight");
        return weight;

    }

    public static int getHeight (String pokeInput) throws Exception {
        String urlString = "https://pokeapi.co/api/v2/pokemon/" + pokeInput;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(urlString)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        
        JSONObject pokeHeightGrab = new JSONObject(body);
        int height = pokeHeightGrab.getInt("height");
        return height;

    }

    public static void main(String[] args) throws Exception {
         
        Scanner scanner = new Scanner(System.in);
        String userInput;
        int randomNum;
        String stallTime;
        String status = null;

        Random random = new Random();

        System.out.println("Welcome to the wonderful world of Pokemon!\n\nUnfortunately, the Pokemon are sick of fighting eachother and now only are willing to play a simple number game.");
        System.out.println("Fortunately, they are letting YOU pick whatever Pokemon you want! What Pokemon would you like?");
        String userPokemonNameJsonCalls = scanner.nextLine();
        System.out.println("\nYou picked " + userPokemonNameJsonCalls.toUpperCase() + "!\n...\nThats the pokemon that you want? Alright.");
        System.out.println("Your Pokemon's stats are:\nHP: " + getHP(userPokemonNameJsonCalls) + "\nAttack: " + getAttack(userPokemonNameJsonCalls) + "\nWeight: " + getWeight(userPokemonNameJsonCalls) + "\nHeight: " + getHeight(userPokemonNameJsonCalls));
        System.out.println("Is this the Pokemon you would like to use? y/n");
        userInput = scanner.nextLine();
        
        if (userInput.equals("n")){
            while (!userInput.equals("y")) {
                System.out.println("Alright, then what Pokemone would you like?");
                userPokemonNameJsonCalls = scanner.nextLine();
                System.out.println("\nYou picked " + userPokemonNameJsonCalls.toUpperCase() + "!\n...\nThats the pokemon that you want? Alright.");
                System.out.println("Your Pokemon's stats are:\nHP: " + getHP(userPokemonNameJsonCalls) + "\nAttack: " + getAttack(userPokemonNameJsonCalls) + "\nWeight: " + getWeight(userPokemonNameJsonCalls) + "\nHeight: " + getHeight(userPokemonNameJsonCalls));
                System.out.println("Is this the Pokemon you would like to use? y/n");
                userInput = scanner.nextLine();
            }   
        }

        Pokemon userPokemon = new Pokemon(userPokemonNameJsonCalls, getWeight(userPokemonNameJsonCalls), getHeight(userPokemonNameJsonCalls), getHP(userPokemonNameJsonCalls), getAttack(userPokemonNameJsonCalls));

        String oppPokemonNameJsonCalls = randomPokemon();
        System.out.println("\nA Pokemon has been picked for yours to \"fight!\"\nYou will be \"fighting\" " + oppPokemonNameJsonCalls.toUpperCase() + "!");
        String oppPokeName = oppPokemonNameJsonCalls;

        Pokemon oppPokemon = new Pokemon(oppPokemonNameJsonCalls, getWeight(oppPokemonNameJsonCalls), getHeight(oppPokemonNameJsonCalls), getHP(oppPokemonNameJsonCalls), getAttack(oppPokemonNameJsonCalls));
        
        boolean gameGoin = true;

        while (gameGoin == true){
            String userPokeName = userPokemon.getName();
            
            System.out.println("\nAlright, let's see if you win!");

            System.out.println("\nYOUR POKEMON IS " + userPokeName.toUpperCase() + "!!!\nYOUR OPPONENT'S POKEMON IS " + oppPokeName.toUpperCase() + "!!!\n\nPress enter to continue!");
            stallTime = scanner.nextLine();

            int min = 1;
            int max = 4;
            
            // checks your pokemons stats comopaired to the other. changes status based on the combination of differences 
            if (userPokemon.getAttack() != oppPokemon.getAttack()) {
                if (userPokemon.getAttack() > oppPokemon.getHP() && (userPokemon.getWeight() > oppPokemon.getWeight() || userPokemon.getHeight() > oppPokemon.getHeight())) {
                    status = "winBig";
                } else if (userPokemon.getAttack() > oppPokemon.getHP() && (userPokemon.getWeight() < oppPokemon.getWeight() || userPokemon.getHeight() < oppPokemon.getHeight())) {
                    status = "winSmall";
                } else if (userPokemon.getAttack() < oppPokemon.getHP() && (userPokemon.getWeight() > oppPokemon.getWeight() || userPokemon.getHeight() > oppPokemon.getHeight())) {
                    status = "loseBig";
                } else if (userPokemon.getAttack() < oppPokemon.getHP() && (userPokemon.getWeight() < oppPokemon.getWeight() || userPokemon.getHeight() < oppPokemon.getHeight())) {
                    status = "loseSmall";
                }
            } else {
                status = "draw";
            }

            randomNum = random.nextInt(max - min + 1) + min;

            // displays little flavor text based on status set earlier
            if (status.equals("winBig")) {
                if (randomNum == 1) {
                    System.out.println("Your Pokemon DESTROYED the other one! It was a blood bath!");
                } else if (randomNum == 2) {
                    System.out.println("Your Pokemon was MUCH bigger then the other! It wasn't even close to being fair!");
                } else if (randomNum == 3) {
                    System.out.println("Your Pokemon RIPPED the other to shreds! It was horrific to watch :(");
                } else if (randomNum == 4) {
                    System.out.println("Your Pokemon wasn't even TOUCHED by the other! You should maybe keep an eye on them, I think they're a little unstable...");
                }
            } else if (status.equals("winSmall")) {
                if (randomNum == 1) {
                    System.out.println("Dispite the other Pokemons larger size, your Pokemon was able to win! You must have some great luck!");
                } else if (randomNum == 2) {
                    System.out.println("Your Pokemon was somehow able to overcome it's major disadvantage! Wowzers!!!!");
                } else if (randomNum == 3) {
                    System.out.println("HOLY #@%$! Your Pokemon somehow won! Great job!");
                } else if (randomNum == 4) {
                    System.out.println("Your Pokemon falls to its knees, having beaten the beast that faced them. They hurt. They are tired. They won. YEAAAAAAAAHH!!!!!!!!");
            
                }
            } else if (status.equals("loseBig")) {
                if (randomNum == 1) {
                    System.out.println("Your Pokemon somehow lost, dispite it's major advantages! Very sad.");
                } else if (randomNum == 2) {
                    System.out.println("Wow. That was crazy. You lost.");
                } else if (randomNum == 3) {
                    System.out.println("Oof, even with your Pokemon's size? Unfortunate loss.");
                } else if (randomNum == 4) {
                    System.out.println("How did your Pokemon lose?? What did you do to it????");
                }
            } else if (status.equals("loseSmall")) {
                if (randomNum == 1) {
                    System.out.println("Yeah. That's about I thought was gonna happen. Your Pokemon lost");
                } else if (randomNum == 2) {
                    System.out.println("Wow, clean up on aisle YOUR POKEMON!");
                } else if (randomNum == 3) {
                    System.out.println("That was a blood bath! I can't even reconize your Pokemon anymore!");
                } else if (randomNum == 4) {
                    System.out.println("I'm... I'm very sorry for your loss. (Your Pokemon lost!)");
                }
            } else if (status.equals("draw")){
                System.out.println("DRAW!!");
            }
            
            // sets up the new enemy pokemon
            oppPokemon.name = randomPokemon();
            oppPokemon.weight = getWeight(oppPokeName);
            oppPokemon.height = getHeight(oppPokeName);
            oppPokemon.HP = getHP(oppPokeName);
            oppPokemon.attack = getAttack(oppPokeName);
            
            oppPokeName = oppPokemon.getName();

            // asks if you want to keep goin if you lose
            if (status.equals("loseBig") || status.equals("loseSmall")) {
                System.out.println("Your Pokemon lost, would you like to keep going? y/n");
                userInput = scanner.nextLine();

                if (userInput.equals("y")) {
                    System.out.println("Alright, would you like to use the same Pokemon? y/n");
                    userInput = scanner.nextLine();

                    if (userInput.equals("n")) {
                    System.out.println("Alright, then what Pokemon would you like?");
                    userPokemonNameJsonCalls = scanner.nextLine();
                    System.out.println("\nYou picked " + userPokemonNameJsonCalls.toUpperCase() + "!\n...\nThats the pokemon that you want? Alright.");
                    System.out.println("Your Pokemon's stats are:\nHP: " + getHP(userPokemonNameJsonCalls) + "\nAttack: " + getAttack(userPokemonNameJsonCalls) + "\nWeight: " + getWeight(userPokemonNameJsonCalls) + "\nHeight: " + getHeight(userPokemonNameJsonCalls));
                    System.out.println("Is this the Pokemon you would like to use? y/n");
                    userInput = scanner.nextLine();

                    while (!userInput.equals("y")) {
                        System.out.println("Alright, then what Pokemone would you like?");
                        userPokemonNameJsonCalls = scanner.nextLine();
                        System.out.println("\nYou picked " + userPokemonNameJsonCalls.toUpperCase() + "!\n...\nThats the pokemon that you want? Alright.");
                        System.out.println("Your Pokemon's stats are:\nHP: " + getHP(userPokemonNameJsonCalls) + "\nAttack: " + getAttack(userPokemonNameJsonCalls) + "\nWeight: " + getWeight(userPokemonNameJsonCalls) + "\nHeight: " + getHeight(userPokemonNameJsonCalls));
                        System.out.println("Is this the Pokemon you would like to use? y/n");
                        userInput = scanner.nextLine();
                    }   

                    } else {
                        System.out.println("Alright, we'll keep going with " + userPokemon.getName() + "!!!");
                    }
                } else {
                    System.out.println("Well, alright. Better luck next time! Byebye!");
                    gameGoin = false;
                }
            
            }
        }
        scanner.close();
    }
}
