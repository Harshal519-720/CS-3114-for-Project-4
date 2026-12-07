public class GraphProject
{
    /**
     * Main method for the SongsDB program.
     *
     * @param args
     *            command line parameters
     */
    public static void main(String[] args)
    {
        if (args.length != 2)
        {
            return;
        }

        int initialHashSize = Integer.parseInt(args[0]);
        String commandFile = args[1];

        CommandProcessor processor = new CommandProcessor(initialHashSize);

        try
        {
            processor.processFile(commandFile);
        }
        catch (java.io.FileNotFoundException exception)
        {
            System.out.println("File not found: " + commandFile);
        }
    }
}
