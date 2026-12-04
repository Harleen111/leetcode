#include <string> 



class Solution {

public:



    char repeatedCharacter(string s) {

        int charBitmask = 0; 



        for (int i = 0; i < s.length(); ++i) {

            int charIndex = s[i] - 'a';



            if ((charBitmask >> charIndex) & 1) {

                return s[i]; 

            }



            charBitmask |= 1 << charIndex;

        }





        throw std::logic_error("No repeated characters in input string.");

    }

};