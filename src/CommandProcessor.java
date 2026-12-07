import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Processes commands for the SongsDB project.
 *
 * @author Tvesa Soni
 * @author Harshal Kukkala
 * @version 12/06/2026
 */
public class CommandProcessor
{
    private Hash artistTable;
    private Hash songTable;
    private Graph graph;

    /**
     * Creates a command processor.
     *
     * @param initialSize
     *            initial size of each hash table
     */
    public CommandProcessor(int initialSize)
    {
        artistTable = new Hash(initialSize);
        songTable = new Hash(initialSize);
        graph = new Graph();
    }


    /**
     * Processes all commands contained in a file.
     *
     * @param fileName
     *            command file name
     * @throws FileNotFoundException
     *             if the command file cannot be found
     */
    public void processFile(String fileName)
        throws FileNotFoundException
    {
        Scanner scanner = new Scanner(new File(fileName));

        while (scanner.hasNextLine())
        {
            processCommand(scanner.nextLine());
        }

        scanner.close();
    }


    /**
     * Processes one command.
     *
     * @param command
     *            command to process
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
     * Processes an insert command.
     *
     * @param information
     *            artist and song separated by SEP
     */
    private void processInsert(String information)
    {
        String separator = "<SEP>";
        int separatorPosition = information.indexOf(separator);

        String artist = information.substring(0, separatorPosition);
        String song =
            information.substring(separatorPosition + separator.length());

        int artistNode = artistTable.search(artist);
        int songNode = songTable.search(song);

        // The exact artist-song pair is already in the database
        if (artistNode != -1 && songNode != -1
            && graph.hasEdge(artistNode, songNode))
        {
            System.out.println(
                "|" + information
                    + "| duplicates a record already in the database.");
            return;
        }

        if (artistNode == -1)
        {
            artistNode = graph.addNode();

            int oldSize = artistTable.getSize();
            artistTable.insert(artist, artistNode);

            if (artistTable.getSize() > oldSize)
            {
                System.out.println("Artist hash table size doubled.");
            }

            System.out
                .println("|" + artist + "| is added to the Artist database.");
        }

        if (songNode == -1)
        {
            songNode = graph.addNode();

            int oldSize = songTable.getSize();
            songTable.insert(song, songNode);

            if (songTable.getSize() > oldSize)
            {
                System.out.println("Song hash table size doubled.");
            }

            System.out.println("|" + song + "| is added to the Song database.");
        }

        graph.addEdge(artistNode, songNode);
    }


    /**
     * Removes an artist.
     *
     * @param artist
     *            artist to remove
     */
    private void processRemoveArtist(String artist)
    {
        int node = artistTable.remove(artist);

        if (node == -1)
        {
            System.out.println(
                "|" + artist + "| does not exist in the Artist database.");
        }
        else
        {
            graph.removeNode(node);

            System.out.println(
                "|" + artist + "| is removed from the Artist database.");
        }
    }


    /**
     * Removes a song.
     *
     * @param song
     *            song to remove
     */
    private void processRemoveSong(String song)
    {
        int node = songTable.remove(song);

        if (node == -1)
        {
            System.out
                .println("|" + song + "| does not exist in the Song database.");
        }
        else
        {
            graph.removeNode(node);

            System.out
                .println("|" + song + "| is removed from the Song database.");
        }
    }


    /**
     * Prints information about the graph.
     */
    private void printGraph()
    {
        System.out.println(
            "There are " + graph.getComponentCount() + " connected components");

        System.out.println(
            "The largest connected component has "
                + graph.getLargestComponentSize() + " elements");
    }


    /**
     * Gets the artist hash table.
     *
     * @return artist hash table
     */
    public Hash getArtistTable()
    {
        return artistTable;
    }


    /**
     * Gets the song hash table.
     *
     * @return song hash table
     */
    public Hash getSongTable()
    {
        return songTable;
    }


    /**
     * Gets the graph.
     *
     * @return graph
     */
    public Graph getGraph()
    {
        return graph;
    }
}
