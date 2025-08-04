package defpackage;

import android.media.MediaMuxer;
import androidx.media3.muxer.Muxer$MuxerException;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class le4 implements j26, vc9, god {
    public long a;

    public le4(int i) {
        switch (i) {
            case 4:
                this.a = -9223372036854775807L;
                break;
            default:
                this.a = -1L;
                break;
        }
    }

    public long a(long j) {
        if (j == -1) {
            this.a = -1L;
            return -1L;
        }
        long j2 = this.a;
        if (j2 == -1 || j < j2) {
            this.a = j;
            return 0L;
        }
        long j3 = j - j2;
        this.a = j;
        return j3;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        pec pecVarA = pec.a(1, "SELECT * FROM draft_uploads WHERE chat_id = ?");
        pecVarA.j(1, this.a);
        return new ox7(new mm4((nm4) obj, pecVarA, 1));
    }

    @Override // defpackage.vc9
    public ws6 b(int i) {
        if (i == 2) {
            return pz5.w0;
        }
        if (i == 1) {
            return pz5.x0;
        }
        po5 po5Var = ws6.b;
        return e8c.X;
    }

    @Override // defpackage.vc9
    public yc9 k(String str) {
        try {
            return new pz5(new MediaMuxer(str, 0), this.a);
        } catch (IOException e) {
            throw new Muxer$MuxerException("Error creating muxer", e);
        }
    }

    @Override // defpackage.god
    public fod w() {
        return new v4b(this);
    }
}
