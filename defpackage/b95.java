package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class b95 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ b95(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.j6
    public final void run() {
        List list = this.b;
        switch (this.a) {
            case 0:
                udd.p("l95", "onNotifRemoved: removed sticker sets %s from cache", list);
                break;
            case 1:
                udd.p("l95", "onListUpdated: success store stickers sets=%s", list);
                break;
            case 2:
                udd.p("fa5", "onAssetsUpdate: success store stickers %s", list);
                break;
            case 3:
                udd.p("fa5", "removeFromFavorites: ids=%s", list);
                break;
            case 4:
                udd.p("fa5", "onListUpdated: success store stickers %s", list);
                break;
            case 5:
                udd.p("fa5", "onNotifRemoved: removed stickers %s from cache", list);
                break;
            case 6:
                udd.p("lud", "storeStickerSets: success for sets = %s", list);
                break;
            default:
                udd.p("jee", "awaitNoTasksByTypes: finished for types=%s", list);
                break;
        }
    }
}
