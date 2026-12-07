import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Processes commands for the SongsDB program.
 *
 * @author Tvesa Soni
 * @author Harshal Kukkala
 * @version 12/06/2026
 */
public class CommandProcessor
{
    // Hash table for artists
    private Hash artistTable;

    // Hash table for songs
    private Hash songTable;

    // Graph containing artists and songs
    private Graph graph;

    /**
     * Creates a command processor.
     *
     * @param initialSize
     *            Initial hash table size
     */
    public CommandProcessor(int initialSize)
    {
        artistTable = new Hash(initialSize, "Artist");
        songTable = new Hash(initialSize, "Song");
        graph = new Graph();
    }


    /**
     * Reads and processes commands from a file.
     *
     * @param fileName
     *            Name of the command file
     * @throws FileNotFoundException
     */
    public void processFile(String fileName)
        throws FileNotFoundException
    {
        // Scanner for reading the command file
        Scanner scanner = new Scanner(new File(fileName));

        while (scanner.hasNextLine())
        {
            processCommand(scanner.nextLine());
        }

        scanner.close();
    }


    /**
     * Processes an individual command.
     *
     * @param command
     *            Command to process
     */
    public void processCommand(String command)
    {
        if (command.startsWith("insert "))
        {
            processInsert(command.substring(7));
        }
        else if (command.startsWith("remove artist "))
        {
            processRemoveArtist(command.substring(14));
        }
        else if (command.startsWith("remove song "))
        {
            processRemoveSong(command.substring(12));
        }
        else if (command.equals("print artist"))
        {
            artistTable.print("artist");
        }
        else if (command.equals("print song"))
        {
            songTable.print("song");
        }
        else if (command.equals("print graph"))
        {
            printGraph();
        }
    }


    /**
     * Inserts an artist and song into the database.
     *
     * @param information
     *            Artist and song separated by SEP
     */
    private void processInsert(String information)
    {
        // Separator between artist and song
        String separator = "<SEP>";

        // Position of the separator
        int separatorPosition = information.indexOf(separator);

        // Artist name
        String artist = information.substring(0, separatorPosition);

        // Song name
        String song = information.substring(
            separatorPosition + separator.length());

        // Graph node index of the artist
        int artistNode = artistTable.search(artist);

        // Graph node index of the song
        int songNode = songTable.search(song);

        // Check whether the recording already exists
        if (artistNode != -1 && songNode != -1
            && graph.hasEdge(artistNode, songNode))
        {
            System.out.println("|" + information
                + "| duplicates a record already in the database.");
            return;
        }

        // Insert the artist if it does not exist
        if (artistNode == -1)
        {
            artistNode = graph.addNode();
            artistTable.insert(artist, artistNode);

            System.out.println("|" + artist
                + "| is added to the Artist database.");
        }

        // Insert the song if it does not exist
        if (songNode == -1)
        {
            songNode = graph.addNode();
            songTable.insert(song, songNode);

            System.out.println("|" + song
                + "| is added to the Song database.");
        }

        // Connect the artist and song
        graph.addEdge(artistNode, songNode);
    }


    /**
     * Removes an artist from the database.
     *
     * @param artist
     *            Artist name
     */
    private void processRemoveArtist(String artist)
    {
        // Graph node index of the removed artist
        int node = artistTable.remove(artist);

        if (node == -1)
        {
            System.out.println("|" + artist
                + "| does not exist in the Artist database.");
        }
        else
        {
            graph.removeNode(node);

            System.out.println("|" + artist
                + "| is removed from the Artist database.");
        }
    }


    /**
     * Removes a song from the database.
     *
     * @param song
     *            Song name
     */
    private void processRemoveSong(String song)
    {
        // Graph node index of the removed song
        int node = songTable.remove(song);

        if (node == -1)
        {
            System.out.println("|" + song
                + "| does not exist in the Song database.");
        }
        else
        {
            graph.removeNode(node);

            System.out.println("|" + song
                + "| is removed from the Song database.");
        }
    }


    /**
     * Prints information about the graph components.
     */
    private void printGraph()
    {
        System.out.println("There are "
            + graph.getComponentCount()
            + " connected components");

        System.out.println("The largest connected component has "
            + graph.getLargestComponentSize()
            + " elements");
    }


    /**
     * Returns the artist hash table.
     *
     * @return Artist hash table
     */
    public Hash getArtistTable()
    {
        return artistTable;
    }


    /**
     * Returns the song hash table.
     *
     * @return Song hash table
     */
    public Hash getSongTable()
    {
        return songTable;
    }


    /**
     * Returns the graph.
     *
     * @return Graph containing artists and songs
     */
    public Graph getGraph()
    {
        return graph;
    }
}
