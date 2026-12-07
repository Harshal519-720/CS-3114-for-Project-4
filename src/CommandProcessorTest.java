import student.TestCase;

/**
 * Tests the CommandProcessor class.
 *
 * @author Tvesa Soni
 * @author Harshal Kukkala
 * @version 12/06/2026
 */
public class CommandProcessorTest
    extends TestCase
{
    private CommandProcessor processor;

    /**
     * Creates a processor before each test.
     */
    public void setUp()
    {
        processor = new CommandProcessor(10);
        systemOut().clearHistory();
    }


    /**
     * Tests inserting an artist and song.
     */
    public void testInsert()
    {
        processor.processCommand("insert Drake<SEP>God's Plan");

        assertEquals(1, processor.getArtistTable().getCount());
        assertEquals(1, processor.getSongTable().getCount());
        assertEquals(2, processor.getGraph().getNodeCount());

        int artist = processor.getArtistTable().search("Drake");

        int song = processor.getSongTable().search("God's Plan");

        assertTrue(processor.getGraph().hasEdge(artist, song));
    }


    /**
     * Tests inserting duplicate records.
     */
    public void testDuplicateInsert()
    {
        processor.processCommand("insert Drake<SEP>God's Plan");
        processor.processCommand("insert Drake<SEP>God's Plan");

        assertEquals(1, processor.getArtistTable().getCount());
        assertEquals(1, processor.getSongTable().getCount());
        assertEquals(2, processor.getGraph().getNodeCount());
    }


    /**
     * Tests removing an artist.
     */
    public void testRemoveArtist()
    {
        processor.processCommand("insert Drake<SEP>God's Plan");

        processor.processCommand("remove artist Drake");

        assertEquals(-1, processor.getArtistTable().search("Drake"));
        assertEquals(0, processor.getArtistTable().getCount());
        assertEquals(1, processor.getGraph().getNodeCount());
    }


    /**
     * Tests removing a song.
     */
    public void testRemoveSong()
    {
        processor.processCommand("insert Drake<SEP>God's Plan");

        processor.processCommand("remove song God's Plan");

        assertEquals(-1, processor.getSongTable().search("God's Plan"));
        assertEquals(0, processor.getSongTable().getCount());
        assertEquals(1, processor.getGraph().getNodeCount());
    }


    /**
     * Tests removing records that do not exist.
     */
    public void testRemoveMissing()
    {
        processor.processCommand("remove artist Nobody");
        processor.processCommand("remove song Nothing");

        assertEquals(0, processor.getArtistTable().getCount());
        assertEquals(0, processor.getSongTable().getCount());
    }


    /**
     * Tests graph component output.
     */
    public void testPrintGraph()
    {
        processor.processCommand("insert Artist1<SEP>Song1");
        processor.processCommand("insert Artist2<SEP>Song2");

        systemOut().clearHistory();

        processor.processCommand("print graph");

        String output = systemOut().getHistory();

        assertTrue(output.contains("2 connected components"));
        assertTrue(output.contains("2 elements"));
    }


    /**
     * Tests printing artist and song tables.
     */
    public void testPrintTables()
    {
        processor.processCommand("insert Artist1<SEP>Song1");

        systemOut().clearHistory();

        processor.processCommand("print artist");
        processor.processCommand("print song");

        String output = systemOut().getHistory();

        assertTrue(output.contains("Artist1"));
        assertTrue(output.contains("Song1"));
    }
}
