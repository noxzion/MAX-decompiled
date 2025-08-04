package defpackage;

import java.io.Closeable;

/* loaded from: classes.dex */
public interface d4e extends Closeable {
    sz5 getReadableDatabase();

    sz5 getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);
}
