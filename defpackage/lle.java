package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;

/* loaded from: classes.dex */
public final class lle extends rg0 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    @Override // defpackage.k50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lle.b(java.nio.ByteBuffer):void");
    }

    @Override // defpackage.rg0
    public final h50 g(h50 h50Var) throws AudioProcessor$UnhandledAudioFormatException {
        int i = h50Var.c;
        if (i == 3 || i == 2 || i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4) {
            return i != 2 ? new h50(h50Var.a, h50Var.b, 2) : h50.e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
    }
}
