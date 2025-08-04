package defpackage;

import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class rt extends pg0 {
    public final long[] X;

    public rt(int i, long j, long[] jArr) {
        super(j, i);
        this.X = jArr;
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.AssetsRemove assetsRemove = new Tasks.AssetsRemove();
        assetsRemove.assetType = b.o(this.o);
        assetsRemove.ids = this.X;
        assetsRemove.requestId = this.a;
        return gr8.toByteArray(assetsRemove);
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.Y0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 5);
        int i = this.o;
        if (i == 0) {
            throw new IllegalArgumentException("type must not be null");
        }
        long[] jArr = this.X;
        if (jArr == null || jArr.length == 0) {
            throw new IllegalArgumentException("ids must not be null or empty");
        }
        dtVar.s("type", hr1.d(i));
        dtVar.i("ids", jArr);
        return dtVar;
    }

    @Override // defpackage.pg0
    public final void u(lbe lbeVar) {
        st stVar = (st) lbeVar;
        if (!stVar.c) {
            d(new uae("asset.task.failed", "failed to remove asset", null));
            return;
        }
        v(stVar.o);
        pl plVar = this.c;
        (plVar != null ? plVar : null).b().c(new tt(this.a));
    }
}
