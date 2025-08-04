package defpackage;

import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class ot extends pg0 {
    public final long X;
    public final long Y;
    public final int Z;

    public ot(long j, int i, long j2, long j3, int i2) {
        super(j, i);
        this.X = j2;
        this.Y = j3;
        this.Z = i2;
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.AssetsMove assetsMove = new Tasks.AssetsMove();
        assetsMove.assetType = b.o(this.o);
        assetsMove.id = this.X;
        assetsMove.requestId = this.a;
        assetsMove.prevId = this.Y;
        assetsMove.position = this.Z;
        return gr8.toByteArray(assetsMove);
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.Z0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 4);
        int i = this.o;
        if (i == 0) {
            throw new IllegalArgumentException("type must not be null");
        }
        long j = this.X;
        if (j == 0) {
            throw new IllegalArgumentException("id must not be null or empty");
        }
        long j2 = this.Y;
        int i2 = this.Z;
        if (j2 <= 0 && i2 < 0) {
            throw new IllegalArgumentException("prevId or position must be set");
        }
        dtVar.s("type", hr1.d(i));
        dtVar.n(j, "id");
        if (j2 > 0) {
            dtVar.n(j2, "prevId");
        } else {
            dtVar.g(i2, "position");
        }
        return dtVar;
    }

    @Override // defpackage.pg0
    public final void u(lbe lbeVar) {
        pt ptVar = (pt) lbeVar;
        if (!ptVar.c) {
            d(new uae("asset.task.failed", "failed to move asset", null));
            return;
        }
        v(ptVar.o);
        pl plVar = this.c;
        (plVar != null ? plVar : null).b().c(new qt(this.a));
    }
}
