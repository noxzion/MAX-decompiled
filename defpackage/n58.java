package defpackage;

import one.me.sdk.media.transformer.impl.MediaInfoRetriever$InvalidMediaTrackException;

/* loaded from: classes2.dex */
public final class n58 implements bpe {
    public xu5 a;
    public final r7e b = new r7e(new ib7(19));

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        while (i > 0) {
            r7e r7eVar = this.b;
            int iMin = Math.min(i, ((byte[]) r7eVar.getValue()).length);
            ijaVar.e(0, (byte[]) r7eVar.getValue(), iMin);
            i -= iMin;
        }
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) {
        int i2 = i;
        while (i2 > 0) {
            r7e r7eVar = this.b;
            int i3 = jz3Var.read((byte[]) r7eVar.getValue(), 0, Math.min(i2, ((byte[]) r7eVar.getValue()).length));
            if (i3 == -1) {
                throw new MediaInfoRetriever$InvalidMediaTrackException("Unexpected end of track");
            }
            i2 -= i3;
        }
        return i;
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        this.a = xu5Var;
    }
}
