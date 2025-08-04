package defpackage;

import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class ct extends pg0 {
    public final long X;

    public ct(int i, long j, long j2) {
        super(j, i);
        this.X = j2;
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.AssetsAdd assetsAdd = new Tasks.AssetsAdd();
        assetsAdd.assetType = b.o(this.o);
        assetsAdd.id = this.X;
        assetsAdd.requestId = this.a;
        return gr8.toByteArray(assetsAdd);
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.W0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 0);
        int i = this.o;
        if (i == 0) {
            throw new IllegalArgumentException("type must not be null");
        }
        long j = this.X;
        if (j == 0) {
            throw new IllegalArgumentException("id must not be null or empty");
        }
        dtVar.s("type", hr1.d(i));
        dtVar.n(j, "id");
        return dtVar;
    }

    @Override // defpackage.pg0
    public final void u(lbe lbeVar) {
        et etVar = (et) lbeVar;
        if (!etVar.c) {
            d(new uae("asset.task.failed", "failed to add asset", null));
            return;
        }
        v(etVar.o);
        pl plVar = this.c;
        (plVar != null ? plVar : null).b().c(new ft(this.a));
    }
}
