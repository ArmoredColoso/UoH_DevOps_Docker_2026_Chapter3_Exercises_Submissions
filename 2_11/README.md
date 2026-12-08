**Brief Discussion:**



I created a Video Web App using 3 pillars (Backend, Frontend, and Reverse Proxy). The app shows videos in a grid form.



**Languages used for each pillar:**



1. **Backend:** Java Programming Language
2. **Frontend:** HTML \& CSS

3\. **Reverse Proxy:** Nginx



**The app consists of 3 sections:**



**1st section includes:** Java logic and http server that retrieve the media files and send them to the frontend upon request.
**2nd section includes:** The webpage layout, titles, categories and the grid design in the form of HTML \& CSS.

**3rd section includes:** The Nginx configuration file that put the frontend and backend requests separate from each other.



**Steps of creating the App:**



1- I wrote a Dockerfile for the frontend that uses httpd apache server as a base image and copied the html code and media directory to the container.
2- I wrote a Dockerfile for the backend that uses eclipse-temurin:21-jdk as a base image and copied the java App to the container.
3- I wrote the nginx.conf file that setup the communication to frontend and backend.
4- I wrote the docker-compose.yaml file that includes the services and their configurations: frontend, backend and nginx.
5- I started the container using docker compose up.
6- The app became live and accessible through the following link: https://localhost:8000

