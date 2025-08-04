package defpackage;

import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class d74 implements j6 {
    public final /* synthetic */ int a;

    public /* synthetic */ d74(int i) {
        this.a = i;
    }

    @Override // defpackage.j6
    public final void run() {
        switch (this.a) {
            case 0:
                udd.n("e74", "clear: cleared repository");
                break;
            case 1:
                udd.n("l95", "onAssetsUpdate: stored fav sticker sets");
                break;
            case 2:
                udd.n("l95", "clear: cleared fav stickers repository");
                break;
            case 3:
                udd.n("fa5", "clear: cleared repository");
                break;
            case 4:
                udd.n("i2c", "clearRecentSearch: success");
                break;
            case 5:
                udd.q("v2c", "RECENT ADDED update handle success");
                break;
            case 6:
                udd.q("v2c", "RECENT REMOVED update handle success");
                break;
            case 7:
                udd.q("v2c", "Add to recents success");
                break;
            case 8:
                wwc wwcVar = tic.a;
                break;
            case 9:
                udd.n("zsd", "Success update recents");
                break;
            case 10:
                udd.n("zsd", "clear: cleared repository");
                break;
            case 11:
                udd.n("lud", "clear: repository cleared");
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                udd.n("ewe", "clear: cleared upload repository");
                break;
            default:
                udd.n("j3f", "clear: success");
                break;
        }
    }
}
