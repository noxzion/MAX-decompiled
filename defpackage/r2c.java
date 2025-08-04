package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public enum r2c implements Serializable {
    UNKNOWN(0),
    EMOJI(1),
    STICKER(2),
    GIF(3),
    ANIMOJI(4);

    public final int a;

    r2c(int i) {
        this.a = i;
    }
}
