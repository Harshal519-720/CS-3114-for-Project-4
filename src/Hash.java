/**
 * Hash table class
 *
 * @author <Put Something Here>
 * @version <Put Something Here>
 */

public class Hash
{

    /**
     * Compute the hash function
     * @param s
     *      The string that we are hashing
     * @param length
     *      Length of the hash table (needed because this method is static)
     * @return
     *      The hash function value (the home slot in the table for this key)
     */
	
	// Array that stores the hash table entries
	private HashEntry[] table;

	// Number of active records in the hash table
	private int count;
	
	// Type of database (Artist or Song)
	private String type;
	
	/**
	 * Stores a name and its corresponding graph node.
	 */
	private class HashEntry
	{
	    // Name of the artist or song
	    private String key;

	    // Index of the corresponding graph node
	    private int node;

	    // Indicates whether the entry is a tombstone
	    private boolean deleted;
	    
	    public HashEntry(String key, int node)
	    {
	    	this.key = key;
	        this.node = node;
	        this.deleted = false;
	    }
	}
	
	public Hash(int size, String type)
    {
		table = new HashEntry[size];
	    count = 0;
	    this.type = type;
    }
	
    public static int h(String s, int length)
    {
        int intLength = s.length() / 4;
        long sum = 0;
        for (int j = 0; j < intLength; j++)
        {
            char[] c = s.substring(j * 4, (j * 4) + 4).toCharArray();
            long mult = 1;
            for (int k = 0; k < c.length; k++)
            {
                sum += c[k] * mult;
                mult *= 256;
            }
        }

        char[] c = s.substring(intLength * 4).toCharArray();
        long mult = 1;
        for (int k = 0; k < c.length; k++)
        {
            sum += c[k] * mult;
            mult *= 256;
        }

        return (int)(Math.abs(sum) % length);
    }
        
        public int search(String key) {
        	// Home slot of the key
            int home = h(key, table.length);

            // Search using quadratic probing
            for (int i = 0; i < table.length; i++)
            {
                // Current slot being checked
                int index = (int)((home + (long)i * i) % table.length);

                if (table[index] == null)
                {
                    return -1;
                }

                if (!table[index].deleted && table[index].key.equals(key))
                {
                    return table[index].node;
                }
            }

            return -1;
        
    }
        
        public boolean insert(String key, int node)
        {
        	if (search(key) != -1)
            {
                return false;
            }

            if (count >= table.length / 2)
            {
                resize();
            }

            while (true)
            {
                // Home slot of the key
                int home = h(key, table.length);

                // Probe counter
                for (int i = 0; i < table.length; i++)
                {
                    // Current slot being checked
                    int index = (int)((home + (long)i * i) % table.length);

                    if (table[index] == null || table[index].deleted)
                    {
                        table[index] = new HashEntry(key, node);
                        count++;
                        return true;
                    }
                }

                resize();
            }
        }
        
        /**
         * Doubles the size of the hash table and rehashes
         * all active records.
         */
        private void resize()
        {
        	// Save the old hash table
            HashEntry[] oldTable = table;

            // Create a table with twice the previous capacity
            table = new HashEntry[oldTable.length * 2];

            // Print the expansion message
            System.out.println(type + " hash table size doubled.");

            // Reset the number of active records
            count = 0;

            // Reinsert all active records
            for (int i = 0; i < oldTable.length; i++)
            {
                if (oldTable[i] != null && !oldTable[i].deleted)
                {
                    insert(oldTable[i].key, oldTable[i].node);
                }
            }
        }
        
        
        /**
         * Removes a record from the hash table.
         *
         * @param key
         *            Name of the artist or song to remove
         * @return The graph node index, or -1 if not found
         */
        public int remove(String key)
        {
            // Home slot of the key
            int home = h(key, table.length);

            // Probe counter
            for (int i = 0; i < table.length; i++)
            {
                // Current slot being checked
                int index = (int)((home + (long)i * i) % table.length);

                if (table[index] == null)
                {
                    return -1;
                }

                if (!table[index].deleted && table[index].key.equals(key))
                {
                    table[index].deleted = true;
                    count--;
                    return table[index].node;
                }
            }

            return -1;
        }
        
        
        /**
         * Prints the contents of the hash table.
         *
         * @param type
         *            Type of database (artist or song)
         */
        public void print(String type)
        {
            // Index of each hash table slot
            for (int i = 0; i < table.length; i++)
            {
                if (table[i] != null)
                {
                    if (table[i].deleted)
                    {
                        System.out.println(i + ": TOMBSTONE");
                    }
                    else
                    {
                        System.out.println(i + ": |" + table[i].key + "|");
                    }
                }
            }

            System.out.println("total " + type + "s: " + count);
        }
        
        
        /**
         * Returns the number of active records.
         *
         * @return Number of active records
         */
        public int getCount()
        {
            return count;
        }
        
        
        /**
         * Returns the current size of the hash table.
         *
         * @return Hash table capacity
         */
        public int getSize()
        {
            return table.length;
        }
        
}
