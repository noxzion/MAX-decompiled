package defpackage;

import android.net.Uri;
import java.io.File;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final /* synthetic */ class qf5 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ag5 b;

    public /* synthetic */ qf5(ag5 ag5Var, int i) {
        this.a = i;
        this.b = ag5Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                ag5 ag5Var = this.b;
                URI uri = ag5Var.h;
                String str = ag5Var.a == 1 ? "application/octet-stream" : "application/x-binary; charset=x-user-defined";
                StringBuilder sb = new StringBuilder("POST ");
                sb.append(uri.getRawPath());
                sb.append('?');
                sb.append(uri.getRawQuery());
                sb.append(" HTTP/1.1\nHost: ");
                sb.append(uri.getHost());
                sb.append("\nContent-Type: ");
                sb.append(str);
                sb.append('\n');
                File file = ag5Var.i;
                String str2 = ag5Var.b;
                sb.append("Content-Disposition: attachment; filename=" + (ag5Var.a == 5 ? (str2 == null || str2.length() == 0) ? file.getName() : Uri.encode(str2) : (str2 == null || str2.length() == 0) ? String.valueOf(file.getName().hashCode()) : Uri.encode(str2)) + "\n");
                sb.append("X-Uploading-Mode: parallel\nConnection: keep-alive\nUser-Agent: ");
                String strL = me4.l(sb, (String) ag5Var.c.e.getValue(), '\n');
                if (ag5Var.u) {
                    String str3 = ag5Var.d;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, str3, "Prepared sharedHeaders: ".concat(strL), null);
                    }
                }
                byte[] bytes = strL.getBytes(e22.a);
                ByteBuffer byteBufferPut = ((xr0) ag5Var.g.getValue()).a(bytes.length).put(bytes);
                byteBufferPut.flip();
                return byteBufferPut;
            default:
                ag5 ag5Var2 = this.b;
                return AsynchronousFileChannel.open(Paths.get(ag5Var2.i.getPath(), new String[0]), Collections.singleton(StandardOpenOption.READ), (ExecutorService) ag5Var2.e.getValue(), new FileAttribute[0]);
        }
    }
}
