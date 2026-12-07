import student.TestCase;

/**
 * @author <Put something here>
 * @version <Put something here>
 */
public class HashTest extends TestCase {
	
	private Hash hash;
    /**
     * Sets up the tests that follow. In general, used for initialization
     */
    public void setUp() {
    	hash = new Hash(10, "Artist");
    }


    /**
     * Check out the sfold method
     *
     * @throws Exception
     *             either a IOException or FileNotFoundException
     */
    public void testSfold() throws Exception {
        assertTrue(Hash.h("a", 10000) == 97);
        assertTrue(Hash.h("b", 10000) == 98);
        assertTrue(Hash.h("aaaa", 10000) == 1873);
        assertTrue(Hash.h("aaab", 10000) == 9089);
        assertTrue(Hash.h("baaa", 10000) == 1874);
        assertTrue(Hash.h("aaaaaaa", 10000) == 3794);
        assertTrue(Hash.h("Long Lonesome Blues", 10000) == 4635);
        assertTrue(Hash.h("Long   Lonesome Blues", 10000) == 4159);
        assertTrue(Hash.h("long Lonesome Blues", 10000) == 4667);
    }
    
    /**
     * Tests the initial state of the hash table.
     */
    public void testConstructor()
    {
        assertEquals(10, hash.getSize());
        assertEquals(0, hash.getCount());
    }


    /**
     * Tests inserting records into the hash table.
     */
    public void testInsert()
    {
        assertTrue(hash.insert("Artist A", 0));
        assertTrue(hash.insert("Artist B", 1));

        assertEquals(2, hash.getCount());
        assertEquals(0, hash.search("Artist A"));
        assertEquals(1, hash.search("Artist B"));
    }


    /**
     * Tests searching for existing and nonexistent records.
     */
    public void testSearch()
    {
        assertEquals(-1, hash.search("Artist A"));

        hash.insert("Artist A", 0);

        assertEquals(0, hash.search("Artist A"));
        assertEquals(-1, hash.search("Artist B"));
        assertEquals(-1, hash.search("artist a"));
    }


    /**
     * Tests inserting duplicate records.
     */
    public void testDuplicate()
    {
        assertTrue(hash.insert("Artist A", 0));
        assertFalse(hash.insert("Artist A", 1));

        assertEquals(1, hash.getCount());
        assertEquals(0, hash.search("Artist A"));
    }


    /**
     * Tests quadratic probing when keys collide.
     */
    public void testCollision()
    {
        assertTrue(hash.insert("a", 0));
        assertTrue(hash.insert("k", 1));
        assertTrue(hash.insert("u", 2));

        assertEquals(0, hash.search("a"));
        assertEquals(1, hash.search("k"));
        assertEquals(2, hash.search("u"));
        assertEquals(-1, hash.search("A"));

        assertEquals(3, hash.getCount());
        assertEquals(10, hash.getSize());

        systemOut().clearHistory();
        hash.print("artist");

        assertFuzzyEquals(
            "1: |u|\n"
                + "7: |a|\n"
                + "8: |k|\n"
                + "total artists: 3\n",
            systemOut().getHistory());
    }


    /**
     * Tests removing records from the hash table.
     */
    public void testRemove()
    {
        assertEquals(-1, hash.remove("Artist A"));

        hash.insert("Artist A", 0);
        hash.insert("Artist B", 1);

        assertEquals(0, hash.remove("Artist A"));
        assertEquals(-1, hash.search("Artist A"));
        assertEquals(-1, hash.remove("Artist A"));

        assertEquals(1, hash.search("Artist B"));
        assertEquals(1, hash.getCount());
    }


    /**
     * Tests searching through and reusing tombstones.
     */
    public void testTombstone()
    {
        hash.insert("a", 0);
        hash.insert("k", 1);

        assertEquals(0, hash.remove("a"));

        assertEquals(-1, hash.search("a"));
        assertEquals(1, hash.search("k"));

        assertFalse(hash.insert("k", 2));
        assertTrue(hash.insert("u", 2));

        assertEquals(2, hash.search("u"));
        assertEquals(1, hash.search("k"));
        assertEquals(2, hash.getCount());

        systemOut().clearHistory();
        hash.print("artist");

        assertFuzzyEquals(
            "7: |u|\n"
                + "8: |k|\n"
                + "total artists: 2\n",
            systemOut().getHistory());
    }


    /**
     * Tests resizing and rehashing records.
     */
    public void testResize()
    {
        hash.insert("a", 0);
        hash.insert("b", 1);
        hash.insert("c", 2);
        hash.insert("d", 3);
        hash.insert("e", 4);

        assertEquals(10, hash.getSize());
        assertEquals(5, hash.getCount());

        assertFalse(hash.insert("a", 10));
        assertEquals(10, hash.getSize());

        systemOut().clearHistory();

        assertTrue(hash.insert("f", 5));

        assertEquals(20, hash.getSize());
        assertEquals(6, hash.getCount());

        assertEquals(0, hash.search("a"));
        assertEquals(1, hash.search("b"));
        assertEquals(2, hash.search("c"));
        assertEquals(3, hash.search("d"));
        assertEquals(4, hash.search("e"));
        assertEquals(5, hash.search("f"));

        assertFuzzyEquals(
            "Artist hash table size doubled.\n",
            systemOut().getHistory());
    }


    /**
     * Tests resizing a table containing a tombstone.
     */
    public void testResizeWithTombstone()
    {
        hash.insert("a", 0);
        hash.insert("b", 1);
        hash.insert("c", 2);
        hash.insert("d", 3);
        hash.insert("e", 4);

        hash.remove("a");

        hash.insert("f", 5);

        assertEquals(10, hash.getSize());
        assertEquals(5, hash.getCount());

        hash.insert("g", 6);

        assertEquals(20, hash.getSize());
        assertEquals(6, hash.getCount());

        assertEquals(-1, hash.search("a"));
        assertEquals(1, hash.search("b"));
        assertEquals(2, hash.search("c"));
        assertEquals(3, hash.search("d"));
        assertEquals(4, hash.search("e"));
        assertEquals(5, hash.search("f"));
        assertEquals(6, hash.search("g"));

        systemOut().clearHistory();
        hash.print("artist");

        assertFalse(systemOut().getHistory().contains("TOMBSTONE"));
    }


    /**
     * Tests resizing a hash table with an odd capacity.
     */
    public void testOddSize()
    {
        // Hash table with an odd initial capacity
        Hash songHash = new Hash(5, "Song");

        songHash.insert("a", 0);
        songHash.insert("b", 1);

        assertEquals(5, songHash.getSize());

        systemOut().clearHistory();

        songHash.insert("c", 2);

        assertEquals(10, songHash.getSize());
        assertEquals(3, songHash.getCount());

        assertEquals(0, songHash.search("a"));
        assertEquals(1, songHash.search("b"));
        assertEquals(2, songHash.search("c"));

        assertFuzzyEquals(
            "Song hash table size doubled.\n",
            systemOut().getHistory());
    }


    /**
     * Tests printing an empty hash table.
     */
    public void testPrintEmpty()
    {
        systemOut().clearHistory();

        hash.print("artist");

        assertFuzzyEquals(
            "total artists: 0\n",
            systemOut().getHistory());
    }


    /**
     * Tests printing records and tombstones.
     */
    public void testPrint()
    {
        hash.insert("a", 0);
        hash.insert("b", 1);

        hash.remove("a");

        systemOut().clearHistory();

        hash.print("artist");

        assertFuzzyEquals(
            "7: TOMBSTONE\n"
                + "8: |b|\n"
                + "total artists: 1\n",
            systemOut().getHistory());
    }
}
