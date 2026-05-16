El proyecto usa H2 en memoria para facilitar la ejecución y revisión. También se siguió la recomendación del profesor de evitar verbos innecesarios en los endpoints.
Por eso se reemplazaron rutas como /users/register o /flights/create por rutas más REST como POST /users y POST /flights, ya que el método HTTP POST ya indica la acción de creación. 
Sin embargo, se mantuvieron endpoints como /flights/search y /flights/book para respetar el enunciado del proyecto Fly Away.
