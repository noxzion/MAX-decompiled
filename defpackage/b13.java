package defpackage;

import com.facebook.fresco.middleware.HasExtraData;
import java.io.Closeable;

/* loaded from: classes.dex */
public interface b13 extends Closeable, oq6, HasExtraData {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Override // defpackage.oq6
    int getHeight();

    oq6 getImageInfo();

    tjb getQualityInfo();

    int getSizeInBytes();

    @Override // defpackage.oq6
    int getWidth();

    boolean isClosed();

    boolean isStateful();
}
