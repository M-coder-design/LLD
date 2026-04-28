package org.example.Factory;

import org.example.Entities.Location;
import org.example.Entities.Profile;
import org.example.Enums.Gender;
import org.example.Enums.INTEREST;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class ProfileCreationFactory {
    public static Profile createProfile() throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter your username");
        String username = br.readLine();

        System.out.println(String.format("Enter Gender: %s or %s", Gender.MALE.toString(),Gender.FEMALE.toString()));
        String gender = br.readLine();
        while(!gender.equalsIgnoreCase(Gender.MALE.toString()) || !gender.equalsIgnoreCase(Gender.FEMALE.toString()))
        {
            System.out.println(String.format("Your gender was incorrect, Enter Gender: %s or %s", Gender.MALE.toString(),Gender.FEMALE.toString()));
            gender = br.readLine();
        }

        String[] interestOptions = Arrays.stream(INTEREST.values()).map(Enum::name).toArray(String[]::new);
        System.out.println(String.format("Enter interest from options: %s", String.join(",",interestOptions)));
        String input = br.readLine();
        String[] interest = Arrays.stream(input.split(","))
                .map(String::trim)
                .toArray(String[]::new);

        Set<String> validSet = Arrays.stream(interestOptions)
                .collect(Collectors.toSet());

        // Check for invalid entries
        Set<String> finalValidSet = validSet;
        String[] invalid = Arrays.stream(interest)
                .filter(i -> !finalValidSet.contains(i))
                .toArray(String[]::new);

        while(invalid.length>0)
        {
            System.out.println(String.format("Please enter interest from the available options, Enter interest from options: %s", String.join(",",interestOptions)));
            input = br.readLine();
            interest = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .toArray(String[]::new);

            validSet = Arrays.stream(interestOptions)
                    .collect(Collectors.toSet());

            // Check for invalid entries
            Set<String> finalValidSet1 = validSet;
            invalid = Arrays.stream(interest)
                    .filter(i -> !finalValidSet1.contains(i))
                    .toArray(String[]::new);


        }

        int lat = Integer.parseInt(br.readLine());
        int lon = Integer.parseInt(br.readLine());
        Location location = new Location(lat,lon);
        Profile profile = new Profile(username, Gender.valueOf(gender.toUpperCase()), location);
        INTEREST[] userInterests = Arrays.stream(interest).
                map(INTEREST::valueOf)
                .toArray(INTEREST[]::new);
        profile.addInterest(Arrays.asList(userInterests));

        return profile;
    }
}
