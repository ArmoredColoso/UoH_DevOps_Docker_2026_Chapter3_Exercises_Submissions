# Starting from Apache http server base image
FROM httpd:2.4.69-alpine

# Expose the port
EXPOSE 80

# Copy the frontend to the container
COPY index.html /usr/local/apache2/htdocs/
COPY /media /usr/local/apache2/htdocs/media/
