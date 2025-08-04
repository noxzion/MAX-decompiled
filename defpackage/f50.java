package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f50 {
    public final ws6 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public h50 d;
    public h50 e;
    public boolean f;

    public f50(ws6 ws6Var) {
        this.a = ws6Var;
        h50 h50Var = h50.e;
        this.d = h50Var;
        this.e = h50Var;
        this.f = false;
    }

    public final h50 a(h50 h50Var) {
        if (h50Var.equals(h50.e)) {
            throw new AudioProcessor$UnhandledAudioFormatException(h50Var);
        }
        int i = 0;
        while (true) {
            ws6 ws6Var = this.a;
            if (i >= ws6Var.size()) {
                this.e = h50Var;
                return h50Var;
            }
            k50 k50Var = (k50) ws6Var.get(i);
            h50 h50VarE = k50Var.e(h50Var);
            if (k50Var.isActive()) {
                oyb.k(!h50VarE.equals(h50.e));
                h50Var = h50VarE;
            }
            i++;
        }
    }

    public final void b() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            ws6 ws6Var = this.a;
            if (i >= ws6Var.size()) {
                break;
            }
            k50 k50Var = (k50) ws6Var.get(i);
            k50Var.flush();
            if (k50Var.isActive()) {
                arrayList.add(k50Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((k50) arrayList.get(i2)).a();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return k50.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(k50.a);
        return this.c[c()];
    }

    public final boolean e() {
        return this.f && ((k50) this.b.get(c())).d() && !this.c[c()].hasRemaining();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f50)) {
            return false;
        }
        f50 f50Var = (f50) obj;
        ws6 ws6Var = this.a;
        if (ws6Var.size() != f50Var.a.size()) {
            return false;
        }
        for (int i = 0; i < ws6Var.size(); i++) {
            if (ws6Var.get(i) != f50Var.a.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return !this.b.isEmpty();
    }

    public final void g(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            int i = 0;
            while (i <= c()) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    k50 k50Var = (k50) arrayList.get(i);
                    if (!k50Var.d()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : k50.a;
                        long jRemaining = byteBuffer2.remaining();
                        k50Var.b(byteBuffer2);
                        this.c[i] = k50Var.a();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < c()) {
                        ((k50) arrayList.get(i + 1)).c();
                    }
                }
                i++;
            }
        }
    }

    public final void h() {
        if (!f() || this.f) {
            return;
        }
        this.f = true;
        ((k50) this.b.get(0)).c();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(ByteBuffer byteBuffer) {
        if (!f() || this.f) {
            return;
        }
        g(byteBuffer);
    }

    public final void j() {
        int i = 0;
        while (true) {
            ws6 ws6Var = this.a;
            if (i >= ws6Var.size()) {
                this.c = new ByteBuffer[0];
                h50 h50Var = h50.e;
                this.d = h50Var;
                this.e = h50Var;
                this.f = false;
                return;
            }
            k50 k50Var = (k50) ws6Var.get(i);
            k50Var.flush();
            k50Var.reset();
            i++;
        }
    }
}
