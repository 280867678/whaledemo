package me.tvspark.utils.wifitransfer;

import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import org.litepal.util.Const;

/* loaded from: classes.dex */
public abstract class NanoHTTPD {
    final int KL;
    ServerSocket KM;
    Thread KN;
    private TempFileManagerFactory KO;
    private AsyncRunner KP;
    final String hostname;

    /* loaded from: classes.dex */
    public interface AsyncRunner {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable);
    }

    /* loaded from: classes.dex */
    public interface TempFile {
        void delete() throws Exception;

        String getName();
    }

    /* loaded from: classes.dex */
    public interface TempFileManager {
        void clear();

        TempFile ef() throws Exception;
    }

    /* loaded from: classes.dex */
    public interface TempFileManagerFactory {
        TempFileManager eg();
    }

    public abstract Response ee();

    public NanoHTTPD(int i) {
        this(i, (byte) 0);
    }

    private NanoHTTPD(int i, byte b) {
        this.hostname = null;
        this.KL = i;
        this.KO = new DefaultTempFileManagerFactory(this, (byte) 0);
        this.KP = new DefaultAsyncRunner(this, (byte) 0);
    }

    protected static String Illlllllllllll(String str) throws InterruptedException {
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (i < str.length()) {
                char charAt = str.charAt(i);
                if (charAt == '%') {
                    sb.append((char) Integer.parseInt(str.substring(i + 1, i + 3), 16));
                    i += 2;
                } else if (charAt == '+') {
                    sb.append(' ');
                } else {
                    sb.append(charAt);
                }
                i++;
            }
            return sb.toString();
        } catch (Exception unused) {
            throw new InterruptedException();
        }
    }

    /* loaded from: classes.dex */
    public enum Method {
        GET,
        PUT,
        POST,
        DELETE;

        static Method lookup(String str) {
            Method[] values;
            for (Method method : values()) {
                if (method.toString().equalsIgnoreCase(str)) {
                    return method;
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class Response {
        public Status Lb;
        public InputStream Lc;
        public Map<String, String> Ld = new HashMap();
        public String mimeType;

        public Response(Status status, String str, String str2) {
            this.Lb = status;
            this.mimeType = str;
            try {
                this.Lc = new ByteArrayInputStream(str2.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OutputStream outputStream, Status status, String str) {
            new Response(status, "text/plain", str).send(outputStream);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void send(OutputStream outputStream) {
            String str = this.mimeType;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.Lb == null) {
                    throw new Error("sendResponse(): Status can't be null.");
                }
                PrintWriter printWriter = new PrintWriter(outputStream);
                printWriter.print("HTTP/1.0 " + this.Lb.getDescription() + " \r\n");
                if (str != null) {
                    printWriter.print("Content-Type: " + str + "\r\n");
                }
                if (this.Ld == null || this.Ld.get("Date") == null) {
                    printWriter.print("Date: " + simpleDateFormat.format(new Date()) + "\r\n");
                }
                if (this.Ld != null) {
                    for (String str2 : this.Ld.keySet()) {
                        printWriter.print(str2 + ": " + this.Ld.get(str2) + "\r\n");
                    }
                }
                printWriter.print("\r\n");
                printWriter.flush();
                if (this.Lc != null) {
                    int available = this.Lc.available();
                    byte[] bArr = new byte[16384];
                    while (available > 0) {
                        int read = this.Lc.read(bArr, 0, available > 16384 ? 16384 : available);
                        if (read <= 0) {
                            break;
                        }
                        outputStream.write(bArr, 0, read);
                        available -= read;
                    }
                }
                outputStream.flush();
                outputStream.close();
                if (this.Lc != null) {
                    this.Lc.close();
                }
            } catch (IOException unused) {
            }
        }

        /* loaded from: classes.dex */
        public enum Status {
            OK(200, "OK"),
            CREATED(201, "Created"),
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            REDIRECT(301, "Moved Permanently"),
            NOT_MODIFIED(304, "Not Modified"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            RANGE_NOT_SATISFIABLE(TbsListener.ErrorCode.INFO_USE_BACKUP_FILE_INSTALL_BY_SERVER, "Requested Range Not Satisfiable"),
            INTERNAL_ERROR(500, "Internal Server Error");
            
            private String descr;
            private int requestStatus;

            Status(int i, String str) {
                this.requestStatus = i;
                this.descr = str;
            }

            public final int getRequestStatus() {
                return this.requestStatus;
            }

            public final String getDescription() {
                return this.requestStatus + " " + this.descr;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class DefaultTempFile implements TempFile {
        private OutputStream KV;
        private File file;

        public DefaultTempFile(String str) throws IOException {
            this.file = File.createTempFile("NanoHTTPD-", "", new File(str));
            this.KV = new FileOutputStream(this.file);
        }

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.TempFile
        public final void delete() throws Exception {
            this.file.delete();
        }

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.TempFile
        public final String getName() {
            return this.file.getAbsolutePath();
        }
    }

    /* loaded from: classes.dex */
    public class HTTPSession implements Runnable {
        private final TempFileManager KY;
        private InputStream KZ;
        private OutputStream La;

        public HTTPSession(TempFileManager tempFileManager, InputStream inputStream, OutputStream outputStream) {
            this.KY = tempFileManager;
            this.KZ = inputStream;
            this.La = outputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                } catch (IOException e) {
                    Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
                    throw new InterruptedException();
                } catch (Throwable unused) {
                }
                if (this.KZ == null) {
                    return;
                }
                byte[] bArr = new byte[8192];
                int read = this.KZ.read(bArr, 0, 8192);
                int i = 0;
                int i2 = 0;
                while (read > 0) {
                    i += read;
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 3;
                        if (i4 >= i) {
                            i2 = 0;
                            break;
                        } else if (bArr[i3] == 13 && bArr[i3 + 1] == 10 && bArr[i3 + 2] == 13 && bArr[i4] == 10) {
                            i2 = i3 + 4;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (i2 > 0) {
                        break;
                    }
                    read = this.KZ.read(bArr, i, 8192 - i);
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, i)));
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                HashMap hashMap4 = new HashMap();
                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader, hashMap, hashMap2, hashMap3);
                Method lookup = Method.lookup(hashMap.get("method"));
                if (lookup == null) {
                    Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error.");
                    throw new InterruptedException();
                }
                hashMap.get("uri");
                long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap3);
                RandomAccessFile eh = eh();
                if (i2 < i) {
                    eh.write(bArr, i2, i - i2);
                }
                if (i2 < i) {
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww -= (i - i2) + 1;
                } else if (i2 == 0 || Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == Long.MAX_VALUE) {
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = 0;
                }
                int i5 = 512;
                byte[] bArr2 = new byte[512];
                while (i >= 0 && Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww > 0) {
                    i = this.KZ.read(bArr2, 0, i5);
                    HashMap hashMap5 = hashMap2;
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww -= i;
                    if (i > 0) {
                        eh.write(bArr2, 0, i);
                    }
                    hashMap2 = hashMap5;
                    i5 = 512;
                }
                HashMap hashMap6 = hashMap2;
                MappedByteBuffer map = eh.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, eh.length());
                eh.seek(0L);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(eh.getFD())));
                if (Method.POST.equals(lookup)) {
                    String str = "";
                    String str2 = hashMap3.get("content-type");
                    StringTokenizer stringTokenizer = null;
                    if (str2 != null) {
                        stringTokenizer = new StringTokenizer(str2, ",; ");
                        if (stringTokenizer.hasMoreTokens()) {
                            str = stringTokenizer.nextToken();
                        }
                    }
                    if ("multipart/form-data".equalsIgnoreCase(str)) {
                        if (!stringTokenizer.hasMoreTokens()) {
                            Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                            throw new InterruptedException();
                        }
                        String substring = str2.substring(str2.indexOf("boundary=") + "boundary=".length(), str2.length());
                        if (substring.startsWith("\"") && substring.startsWith("\"")) {
                            substring = substring.substring(1, substring.length() - 1);
                        }
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(substring, map, bufferedReader2, hashMap6, hashMap4);
                    } else {
                        String str3 = "";
                        char[] cArr = new char[512];
                        for (int read2 = bufferedReader2.read(cArr); read2 >= 0 && !str3.endsWith("\r\n"); read2 = bufferedReader2.read(cArr)) {
                            str3 = str3 + String.valueOf(cArr, 0, read2);
                        }
                        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str3.trim(), hashMap6);
                    }
                }
                if (Method.PUT.equals(lookup)) {
                    hashMap4.put("content", Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(map, 0, map.limit()));
                }
                NanoHTTPD.this.ee().send(this.La);
                bufferedReader2.close();
                this.KZ.close();
            } finally {
                this.KY.clear();
            }
        }

        private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map<String, String> map) {
            String str = map.get("content-length");
            if (str != null) {
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
            return Long.MAX_VALUE;
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BufferedReader bufferedReader, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) throws InterruptedException {
            String Illlllllllllll;
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                if (!stringTokenizer.hasMoreTokens()) {
                    Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                    throw new InterruptedException();
                }
                map.put("method", stringTokenizer.nextToken());
                if (!stringTokenizer.hasMoreTokens()) {
                    Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                    throw new InterruptedException();
                }
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(63);
                if (indexOf >= 0) {
                    Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nextToken.substring(indexOf + 1), map2);
                    Illlllllllllll = NanoHTTPD.Illlllllllllll(nextToken.substring(0, indexOf));
                } else {
                    Illlllllllllll = NanoHTTPD.Illlllllllllll(nextToken);
                }
                if (stringTokenizer.hasMoreTokens()) {
                    String readLine2 = bufferedReader.readLine();
                    while (readLine2 != null && readLine2.trim().length() > 0) {
                        int indexOf2 = readLine2.indexOf(58);
                        if (indexOf2 >= 0) {
                            map3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(), readLine2.substring(indexOf2 + 1).trim());
                        }
                        readLine2 = bufferedReader.readLine();
                    }
                }
                map.put("uri", Illlllllllllll);
            } catch (IOException e) {
                OutputStream outputStream = this.La;
                Response.Status status = Response.Status.INTERNAL_ERROR;
                Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(outputStream, status, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
                throw new InterruptedException();
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, ByteBuffer byteBuffer, BufferedReader bufferedReader, Map<String, String> map, Map<String, String> map2) throws InterruptedException {
            int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            String readLine;
            String str2;
            String str3;
            Map<String, String> map3;
            int indexOf;
            try {
                byte[] bytes = str.getBytes();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                int i2 = 0;
                int i3 = -1;
                while (i < byteBuffer.limit()) {
                    if (byteBuffer.get(i) == bytes[i2]) {
                        if (i2 == 0) {
                            i3 = i;
                        }
                        i2++;
                        if (i2 == bytes.length) {
                            arrayList.add(Integer.valueOf(i3));
                        } else {
                            i++;
                        }
                    } else {
                        i -= i2;
                    }
                    i2 = 0;
                    i3 = -1;
                    i++;
                }
                int[] iArr = new int[arrayList.size()];
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
                }
                String readLine2 = bufferedReader.readLine();
                int i5 = 1;
                while (readLine2 != null) {
                    if (!readLine2.contains(str)) {
                        Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but next chunk does not start with boundary. Usage: GET /example/file.html");
                        throw new InterruptedException();
                    }
                    i5++;
                    HashMap hashMap = new HashMap();
                    String readLine3 = bufferedReader.readLine();
                    while (readLine3 != null && readLine3.trim().length() > 0) {
                        int indexOf2 = readLine3.indexOf(58);
                        if (indexOf2 != -1) {
                            hashMap.put(readLine3.substring(0, indexOf2).trim().toLowerCase(), readLine3.substring(indexOf2 + 1).trim());
                        }
                        readLine3 = bufferedReader.readLine();
                    }
                    if (readLine3 != null) {
                        String str4 = (String) hashMap.get("content-disposition");
                        if (str4 == null) {
                            Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but no content-disposition info found. Usage: GET /example/file.html");
                            throw new InterruptedException();
                        }
                        StringTokenizer stringTokenizer = new StringTokenizer(str4, "; ");
                        HashMap hashMap2 = new HashMap();
                        while (stringTokenizer.hasMoreTokens()) {
                            String nextToken = stringTokenizer.nextToken();
                            int indexOf3 = nextToken.indexOf(61);
                            if (indexOf3 != -1) {
                                hashMap2.put(nextToken.substring(0, indexOf3).trim().toLowerCase(), nextToken.substring(indexOf3 + 1).trim());
                            }
                        }
                        String str5 = (String) hashMap2.get(Const.TableSchema.COLUMN_NAME);
                        String substring = str5.substring(1, str5.length() - 1);
                        String str6 = "";
                        if (hashMap.get("content-type") == null) {
                            while (readLine3 != null && !readLine3.contains(str)) {
                                readLine3 = bufferedReader.readLine();
                                if (readLine3 != null) {
                                    str6 = readLine3.indexOf(str) == -1 ? str6 + readLine3 : str6 + readLine3.substring(0, indexOf - 2);
                                }
                            }
                            map3 = map;
                            str2 = readLine3;
                            str3 = str6;
                        } else if (i5 > iArr.length) {
                            Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.INTERNAL_ERROR, "Error processing request");
                            throw new InterruptedException();
                        } else {
                            map2.put(substring, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteBuffer, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byteBuffer, iArr[i5 - 2]), (iArr[i5 - 1] - Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww) - 4));
                            String str7 = (String) hashMap2.get(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME);
                            String substring2 = str7.substring(1, str7.length() - 1);
                            do {
                                readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                            } while (!readLine.contains(str));
                            str2 = readLine;
                            str3 = substring2;
                            map3 = map;
                        }
                        map3.put(substring, str3);
                        readLine3 = str2;
                    }
                    readLine2 = readLine3;
                }
            } catch (IOException e) {
                Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
                throw new InterruptedException();
            }
        }

        private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer, int i, int i2) {
            if (i2 > 0) {
                try {
                    TempFile ef = this.KY.ef();
                    ByteBuffer duplicate = byteBuffer.duplicate();
                    FileChannel channel = new FileOutputStream(ef.getName()).getChannel();
                    duplicate.position(i).limit(i + i2);
                    channel.write(duplicate.slice());
                    return ef.getName();
                } catch (Exception e) {
                    PrintStream printStream = System.err;
                    printStream.println("Error: " + e.getMessage());
                }
            }
            return "";
        }

        private RandomAccessFile eh() throws IOException {
            try {
                return new RandomAccessFile(this.KY.ef().getName(), "rw");
            } catch (Exception e) {
                PrintStream printStream = System.err;
                printStream.println("Error: " + e.getMessage());
                return null;
            }
        }

        private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer, int i) {
            while (i < byteBuffer.limit()) {
                if (byteBuffer.get(i) == 13) {
                    i++;
                    if (byteBuffer.get(i) == 10) {
                        i++;
                        if (byteBuffer.get(i) == 13) {
                            i++;
                            if (byteBuffer.get(i) == 10) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            return i + 1;
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, Map<String, String> map) throws InterruptedException {
            if (str == null) {
                map.put("NanoHttpd.QUERY_STRING", "");
                return;
            }
            map.put("NanoHttpd.QUERY_STRING", str);
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                try {
                    String nextToken = stringTokenizer.nextToken();
                    int indexOf = nextToken.indexOf(61);
                    if (indexOf >= 0) {
                        map.put(NanoHTTPD.Illlllllllllll(nextToken.substring(0, indexOf)).trim(), NanoHTTPD.Illlllllllllll(nextToken.substring(indexOf + 1)));
                    } else {
                        map.put(NanoHTTPD.Illlllllllllll(nextToken).trim(), "");
                    }
                } catch (InterruptedException unused) {
                    Response.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.La, Response.Status.BAD_REQUEST, "BAD REQUEST: Bad percent-encoding.");
                    return;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class DefaultTempFileManagerFactory implements TempFileManagerFactory {
        private DefaultTempFileManagerFactory() {
        }

        /* synthetic */ DefaultTempFileManagerFactory(NanoHTTPD nanoHTTPD, byte b) {
            this();
        }

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.TempFileManagerFactory
        public final TempFileManager eg() {
            return new DefaultTempFileManager();
        }
    }

    /* loaded from: classes.dex */
    public static class DefaultTempFileManager implements TempFileManager {
        private final String KW = System.getProperty("java.io.tmpdir");
        private final List<TempFile> KX = new ArrayList();

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.TempFileManager
        public final TempFile ef() throws Exception {
            DefaultTempFile defaultTempFile = new DefaultTempFile(this.KW);
            this.KX.add(defaultTempFile);
            return defaultTempFile;
        }

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.TempFileManager
        public final void clear() {
            for (TempFile tempFile : this.KX) {
                try {
                    tempFile.delete();
                } catch (Exception unused) {
                }
            }
            this.KX.clear();
        }
    }

    /* loaded from: classes.dex */
    class DefaultAsyncRunner implements AsyncRunner {
        private long KU;

        private DefaultAsyncRunner() {
        }

        /* synthetic */ DefaultAsyncRunner(NanoHTTPD nanoHTTPD, byte b) {
            this();
        }

        @Override // me.tvspark.utils.wifitransfer.NanoHTTPD.AsyncRunner
        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable) {
            this.KU++;
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.KU + ")");
            thread.start();
        }
    }
}
