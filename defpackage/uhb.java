package defpackage;

import com.google.firebase.encoders.EncodingException;

/* loaded from: classes.dex */
public final class uhb implements xze {
    public boolean a = false;
    public boolean b = false;
    public cc5 c;
    public final thb d;

    public uhb(thb thbVar) {
        this.d = thbVar;
    }

    @Override // defpackage.xze
    public final xze b(String str) {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.c(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.xze
    public final xze c(boolean z) {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
        this.d.b(this.c, z ? 1 : 0, this.b);
        return this;
    }
}
