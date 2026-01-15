package software.ulpgc.kata2.model;

import software.ulpgc.kata2.io.MovieLoader;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.GZIPInputStream;

public class RemoteMovieLoader implements MovieLoader {
    private  static final int BufferSize = 65536;

    @Override
    public List<Movie> loadAll() {
        try {
            return loadAllFrom(new URL("https://datasets.imdbws.com/title.basics.tsv.gz"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private List<Movie> loadAllFrom(URL url) throws IOException {
        return loadAllFrom(url.openConnection());
    }

    private List<Movie> loadAllFrom(URLConnection connection) throws IOException {
        try (InputStream is = new GZIPInputStream(new BufferedInputStream(connection.getInputStream(), BufferSize))) {
            return loadAllFrom(is);
        }
    }

    private List<Movie> loadAllFrom(InputStream inputStream){
        return loadFrom(new BufferedReader(new InputStreamReader(inputStream)));
    }

    private List<Movie> loadFrom(BufferedReader bufferedReader) {
        List<Movie> list = new ArrayList<>();
        TsvMovieParser parser = new TsvMovieParser();
    }
}
