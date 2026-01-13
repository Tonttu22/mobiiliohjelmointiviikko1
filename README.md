mobiiliohjelmointi natiiviteknologioilla viikkotehtävä 1 Kotlin-perusteet

demo video: https://www.youtube.com/watch?v=OBl2uR-AT8I

sovelluksessa voi lisätä listaan tehtäviä ja käyttää erilaisia funktioita tehtävälistan käsittelyyn.

sovelluksen datamalli perustuu Task-data classiin, joka kuvaa yksittäistä tehtävää.
taskissa on seuraavat kentät:
- id (int)
- title (String)
- description (String)
- priority (Int)
- dueDate (String)
- done (Boolean)

sovellus käyttää kotlin funktioita tehtävälistan käsittelyyn
- addTask -> lisää tehtävälistaan tehtävä
- toggleDone -> vaihtaa tehtävän done booleania
- sortByDueDate -> järjestää listan päivämäärän mukaan ascending tai descending
- filterByDone -> filtteröi tehtävälistaan näkymään vain tehdyt tehtävät

