#!/bin/zsh

./gradlew clean build deploy || exit 1

echo
echo "Success 🙌🥳"
echo "Check the website here: http://psywiki.scienceontheweb.net/"
exit 0
