package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.File;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.id.ExternalIdsResolver;
import ru.ok.messages.media.attaches.AttachPhotoView;
import ru.ok.messages.media.crop.FrgTamCropImage;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.stickers.favorite.FavoriteStickersController$FavoriteStickerControllerException;
import ru.ok.tamtam.stickersets.favorite.FavoriteStickerSetController$FavoriteStickerSetsControllerException;

/* loaded from: classes2.dex */
public final /* synthetic */ class sz implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sz(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        List listP;
        v63 w63Var;
        final int i = 1;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        boolean z5 = true;
        boolean z6 = true;
        boolean z7 = true;
        int i2 = 2;
        gl9 gl9Var = (gl9) ((szc) ((bce) this.b).i.getValue()).k.get();
        gl9Var.getClass();
        hl9 hl9Var = (hl9) this.c;
        int i3 = hl9Var.X;
        if (i3 == 5) {
            udd.q("gl9", "Handle FAVORITE_STICKER_SET update");
            gl9Var.a(hl9Var);
            final l95 l95Var = (l95) gl9Var.a.get();
            final long j = hl9Var.c;
            final List listSingletonList = hl9Var.o;
            bt btVar = hl9Var.Y;
            final int i4 = hl9Var.Z;
            l95Var.getClass();
            udd.p("l95", "onNotifAssetsUpdate: id=%d, updateType=%s, position=%d", Long.valueOf(j), btVar.a, Integer.valueOf(i4));
            int iOrdinal = btVar.ordinal();
            t97 t97Var = l95Var.o;
            n83 n83Var = l95Var.x0;
            if (iOrdinal == 1) {
                f73 f73VarK = new w63(l95Var.b(), i2, new f00(j, 14)).k((qmc) t97Var.getValue());
                f95 f95Var = new f95(j, 0);
                final boolean z8 = z6 ? 1 : 0;
                pn1 pn1Var = new pn1(new of3() { // from class: e95
                    @Override // defpackage.of3
                    public final void accept(Object obj) {
                        long j2 = j;
                        l95 l95Var2 = l95Var;
                        int i5 = z8;
                        Throwable th = (Throwable) obj;
                        l95Var2.getClass();
                        switch (i5) {
                            case 0:
                                Locale locale = Locale.ENGLISH;
                                udd.s("l95", "onNotifUpdated: failed for id: " + j2, th);
                                l95Var2.f();
                                break;
                            default:
                                Locale locale2 = Locale.ENGLISH;
                                udd.s("l95", wn6.k(new StringBuilder("onNotifAdded: failed to add sticker set "), j2, " to cache"), th);
                                l95Var2.f();
                                break;
                        }
                    }
                }, 0, f95Var);
                f73VarK.i(pn1Var);
                n83Var.a(pn1Var);
                return;
            }
            if (iOrdinal == 2) {
                if (ek8.J(listSingletonList)) {
                    listSingletonList = Collections.singletonList(Long.valueOf(j));
                }
                f73 f73VarK2 = new w63(l95Var.b(), i2, new d52(10, listSingletonList)).k((qmc) t97Var.getValue());
                final int i5 = 0;
                pn1 pn1Var2 = new pn1(new of3() { // from class: c95
                    @Override // defpackage.of3
                    public final void accept(Object obj) {
                        List list = listSingletonList;
                        l95 l95Var2 = l95Var;
                        int i6 = i5;
                        Throwable th = (Throwable) obj;
                        l95Var2.getClass();
                        switch (i6) {
                            case 0:
                                udd.s("l95", String.format(Locale.ENGLISH, "onNotifRemoved: failed to remove sticker sets %s from cache", list), th);
                                l95Var2.f();
                                break;
                            default:
                                udd.s("l95", String.format(Locale.ENGLISH, "onListUpdated: failed to store sticker sets=%s", list), th);
                                l95Var2.f();
                                break;
                        }
                    }
                }, 0, new b95(0, listSingletonList));
                f73VarK2.i(pn1Var2);
                n83Var.a(pn1Var2);
                return;
            }
            if (iOrdinal == 3) {
                f73 f73VarK3 = new w63(l95Var.b(), i2, new y85(i4, z7 ? 1 : 0, j)).k((qmc) t97Var.getValue());
                final int i6 = 0;
                pn1 pn1Var3 = new pn1(new b44(l95Var, j, i4, 1), 0, new j6() { // from class: k95
                    @Override // defpackage.j6
                    public final void run() {
                        int i7 = i4;
                        long j2 = j;
                        switch (i6) {
                            case 0:
                                udd.p("l95", "onNotifMoved: success move id=%d to position=%d", Long.valueOf(j2), Integer.valueOf(i7));
                                break;
                            default:
                                udd.p("fa5", "onNotifMoved: success move id=%d to position=%d", Long.valueOf(j2), Integer.valueOf(i7));
                                break;
                        }
                    }
                });
                f73VarK3.i(pn1Var3);
                n83Var.a(pn1Var3);
                return;
            }
            if (iOrdinal == 4) {
                udd.p("l95", "onNotifUpdated: id=%d", Long.valueOf(j));
                final int i7 = 0;
                yhd yhdVarM = new o73(new phd(l95Var.b(), new i74(27), 0), new y63(3, ((lud) l95Var.b.getValue()).d(Collections.singletonList(Long.valueOf(j))))).m((qmc) t97Var.getValue());
                pn1 pn1Var4 = new pn1(new d95(l95Var, i7), 2, new of3() { // from class: e95
                    @Override // defpackage.of3
                    public final void accept(Object obj) {
                        long j2 = j;
                        l95 l95Var2 = l95Var;
                        int i52 = i7;
                        Throwable th = (Throwable) obj;
                        l95Var2.getClass();
                        switch (i52) {
                            case 0:
                                Locale locale = Locale.ENGLISH;
                                udd.s("l95", "onNotifUpdated: failed for id: " + j2, th);
                                l95Var2.f();
                                break;
                            default:
                                Locale locale2 = Locale.ENGLISH;
                                udd.s("l95", wn6.k(new StringBuilder("onNotifAdded: failed to add sticker set "), j2, " to cache"), th);
                                l95Var2.f();
                                break;
                        }
                    }
                });
                yhdVarM.k(pn1Var4);
                n83Var.a(pn1Var4);
                return;
            }
            if (iOrdinal != 5) {
                udd.s("l95", "onNotifAssetsUpdate: unknown asset type", null);
                return;
            }
            udd.p("l95", "onListUpdated: ids=%s", listSingletonList);
            f73 f73VarK4 = new w63(l95Var.b(), i2, new d52(11, listSingletonList)).k((qmc) l95Var.c.getValue());
            pn1 pn1Var5 = new pn1(new of3() { // from class: c95
                @Override // defpackage.of3
                public final void accept(Object obj) {
                    List list = listSingletonList;
                    l95 l95Var2 = l95Var;
                    int i62 = i;
                    Throwable th = (Throwable) obj;
                    l95Var2.getClass();
                    switch (i62) {
                        case 0:
                            udd.s("l95", String.format(Locale.ENGLISH, "onNotifRemoved: failed to remove sticker sets %s from cache", list), th);
                            l95Var2.f();
                            break;
                        default:
                            udd.s("l95", String.format(Locale.ENGLISH, "onListUpdated: failed to store sticker sets=%s", list), th);
                            l95Var2.f();
                            break;
                    }
                }
            }, 0, new b95(1, listSingletonList));
            f73VarK4.i(pn1Var5);
            n83Var.a(pn1Var5);
            return;
        }
        if (i3 != 4) {
            if (i3 == 3) {
                udd.q("gl9", "Handle STICKER_SET update");
                if (hl9Var.Y == bt.UPDATED) {
                    ((pk) gl9Var.d.get()).c(3, Collections.singletonList(Long.valueOf(hl9Var.c)));
                    return;
                }
                Locale locale = Locale.ENGLISH;
                udd.s("gl9", "Unhandled sticker set update type: " + hl9Var, null);
                return;
            }
            if (i3 != 6) {
                Locale locale2 = Locale.ENGLISH;
                udd.s("gl9", "Unhandled notif assets update: " + hl9Var, null);
                return;
            }
            udd.q("gl9", "Handle RECENT update");
            v2c v2cVar = (v2c) gl9Var.e.get();
            ArrayList arrayList = hl9Var.x0;
            List list = hl9Var.y0;
            bt btVar2 = hl9Var.Y;
            List listK = hw4.a;
            if (arrayList == null) {
                v2cVar.getClass();
                listP = listK;
            } else {
                listP = fu7.p(arrayList, (zpc) v2cVar.e.getValue());
            }
            if (list != null) {
                listK = fu7.k(list);
            }
            ArrayList arrayList2 = new ArrayList(listP);
            arrayList2.addAll(listK);
            if (arrayList2.isEmpty()) {
                return;
            }
            Collections.reverse(arrayList2);
            int iOrdinal2 = btVar2.ordinal();
            zef zefVar = v2cVar.f;
            t97 t97Var2 = v2cVar.c;
            if (iOrdinal2 == 1) {
                n2c n2cVarB = v2cVar.b();
                f73 f73VarK5 = new w63(n2cVarB.a.n(), i2, new m2c(n2cVarB, arrayList2, 2)).k((qmc) t97Var2.getValue());
                pn1 pn1Var6 = new pn1(jk9.y0, 0, new d74(5));
                f73VarK5.i(pn1Var6);
                zefVar.a(pn1Var6);
                return;
            }
            if (iOrdinal2 != 2) {
                udd.t("v2c", "Unhandled notif assets update: %s", btVar2);
                return;
            }
            if (listP.isEmpty()) {
                w63Var = c73.a;
            } else {
                int i8 = 0;
                w63Var = new w63(v2cVar.b().c(listP), i8, new y63(1, new s2c(v2cVar, listP, i8)));
            }
            f73 f73VarK6 = w63Var.k((qmc) t97Var2.getValue());
            pn1 pn1Var7 = new pn1(kk9.y0, 0, new d74(6));
            f73VarK6.i(pn1Var7);
            zefVar.a(pn1Var7);
            return;
        }
        udd.q("gl9", "Handle FAVORITE_STICKER update");
        gl9Var.a(hl9Var);
        final fa5 fa5Var = (fa5) gl9Var.b.get();
        final long j2 = hl9Var.c;
        final List listSingletonList2 = hl9Var.o;
        bt btVar3 = hl9Var.Y;
        final int i9 = hl9Var.Z;
        fa5Var.getClass();
        udd.p("fa5", "onNotifAssetsUpdate: id=%d, ids=%s, updateType=%s, position=%d", Long.valueOf(j2), listSingletonList2, btVar3.a, Integer.valueOf(i9));
        int iOrdinal3 = btVar3.ordinal();
        n83 n83Var2 = fa5Var.h;
        nj4 nj4Var = fa5Var.c;
        nj4 nj4Var2 = fa5Var.a;
        if (iOrdinal3 == 1) {
            final int i10 = 0;
            f73 f73VarK7 = new w63(((a95) nj4Var2.get()).a(), i2, new u85(i10, j2, z ? 1 : 0)).k((qmc) nj4Var.get());
            pn1 pn1Var8 = new pn1(new of3() { // from class: ca5
                @Override // defpackage.of3
                public final void accept(Object obj) {
                    long j3 = j2;
                    fa5 fa5Var2 = fa5Var;
                    int i11 = i10;
                    Throwable th = (Throwable) obj;
                    fa5Var2.getClass();
                    switch (i11) {
                        case 0:
                            Locale locale3 = Locale.ENGLISH;
                            udd.s("fa5", wn6.k(new StringBuilder("onNotifAdded: failed to add sticker "), j3, " to cache"), th);
                            fa5Var2.c();
                            break;
                        default:
                            Locale locale4 = Locale.ENGLISH;
                            udd.s("fa5", "onNotifUpdated: failed for id: " + j3, th);
                            fa5Var2.c();
                            break;
                    }
                }
            }, 0, new f95(j2, 4));
            f73VarK7.i(pn1Var8);
            n83Var2.a(pn1Var8);
            return;
        }
        if (iOrdinal3 == 2) {
            if (ek8.J(listSingletonList2)) {
                listSingletonList2 = Collections.singletonList(Long.valueOf(j2));
            }
            f73 f73VarK8 = new w63(((a95) nj4Var2.get()).a(), i2, new d52(8, listSingletonList2)).k((qmc) nj4Var.get());
            final int i11 = 0;
            pn1 pn1Var9 = new pn1(new of3() { // from class: ba5
                @Override // defpackage.of3
                public final void accept(Object obj) {
                    List list2 = listSingletonList2;
                    fa5 fa5Var2 = fa5Var;
                    int i12 = i11;
                    Throwable th = (Throwable) obj;
                    fa5Var2.getClass();
                    switch (i12) {
                        case 0:
                            udd.s("fa5", String.format(Locale.ENGLISH, "onNotifRemoved: failed to remove stickers %s from cache", list2), th);
                            fa5Var2.c();
                            break;
                        default:
                            udd.s("fa5", String.format(Locale.ENGLISH, "onListUpdated: failed to store stickers %s", list2), th);
                            fa5Var2.c();
                            break;
                    }
                }
            }, 0, new b95(5, listSingletonList2));
            f73VarK8.i(pn1Var9);
            n83Var2.a(pn1Var9);
            return;
        }
        if (iOrdinal3 == 3) {
            f73 f73VarK9 = new w63(((a95) nj4Var2.get()).a(), i2, new y85(i9, 0, j2)).k((qmc) nj4Var.get());
            final boolean z9 = z2 ? 1 : 0;
            pn1 pn1Var10 = new pn1(new b44(fa5Var, j2, i9, 2), 0, new j6() { // from class: k95
                @Override // defpackage.j6
                public final void run() {
                    int i72 = i9;
                    long j22 = j2;
                    switch (z9) {
                        case 0:
                            udd.p("l95", "onNotifMoved: success move id=%d to position=%d", Long.valueOf(j22), Integer.valueOf(i72));
                            break;
                        default:
                            udd.p("fa5", "onNotifMoved: success move id=%d to position=%d", Long.valueOf(j22), Integer.valueOf(i72));
                            break;
                    }
                }
            });
            f73VarK9.i(pn1Var10);
            n83Var2.a(pn1Var10);
            return;
        }
        if (iOrdinal3 == 4) {
            udd.p("fa5", "onNotifUpdated: id=%d", Long.valueOf(j2));
            yhd yhdVarM2 = new o73(new phd(((a95) nj4Var2.get()).a(), new i74(25), 0), new y63(3, new mv9(2, new r95(fa5Var, j2, z4 ? 1 : 0)))).m((qmc) nj4Var.get());
            da5 da5Var = new da5(fa5Var, 0);
            final boolean z10 = z3 ? 1 : 0;
            pn1 pn1Var11 = new pn1(da5Var, 2, new of3() { // from class: ca5
                @Override // defpackage.of3
                public final void accept(Object obj) {
                    long j3 = j2;
                    fa5 fa5Var2 = fa5Var;
                    int i112 = z10;
                    Throwable th = (Throwable) obj;
                    fa5Var2.getClass();
                    switch (i112) {
                        case 0:
                            Locale locale3 = Locale.ENGLISH;
                            udd.s("fa5", wn6.k(new StringBuilder("onNotifAdded: failed to add sticker "), j3, " to cache"), th);
                            fa5Var2.c();
                            break;
                        default:
                            Locale locale4 = Locale.ENGLISH;
                            udd.s("fa5", "onNotifUpdated: failed for id: " + j3, th);
                            fa5Var2.c();
                            break;
                    }
                }
            });
            yhdVarM2.k(pn1Var11);
            n83Var2.a(pn1Var11);
            return;
        }
        if (iOrdinal3 != 5) {
            udd.s("fa5", "onNotifAssetsUpdate: unknown asset type", null);
            return;
        }
        udd.p("fa5", "onListUpdated: ids=%s", listSingletonList2);
        f73 f73VarK10 = new w63(((a95) nj4Var2.get()).a(), i2, new d52(6, listSingletonList2)).k((qmc) nj4Var.get());
        b95 b95Var = new b95(4, listSingletonList2);
        final boolean z11 = z5 ? 1 : 0;
        pn1 pn1Var12 = new pn1(new of3() { // from class: ba5
            @Override // defpackage.of3
            public final void accept(Object obj) {
                List list2 = listSingletonList2;
                fa5 fa5Var2 = fa5Var;
                int i12 = z11;
                Throwable th = (Throwable) obj;
                fa5Var2.getClass();
                switch (i12) {
                    case 0:
                        udd.s("fa5", String.format(Locale.ENGLISH, "onNotifRemoved: failed to remove stickers %s from cache", list2), th);
                        fa5Var2.c();
                        break;
                    default:
                        udd.s("fa5", String.format(Locale.ENGLISH, "onListUpdated: failed to store stickers %s", list2), th);
                        fa5Var2.c();
                        break;
                }
            }
        }, 0, b95Var);
        f73VarK10.i(pn1Var12);
        n83Var2.a(pn1Var12);
    }

    @Override // defpackage.j6
    public final void run() throws Throwable {
        List list;
        long j;
        n10 n10Var;
        v00 v00Var;
        switch (this.a) {
            case 0:
                AttachPhotoView attachPhotoView = (AttachPhotoView) this.b;
                attachPhotoView.X0.r((oq6) this.c, attachPhotoView.P0.b.w0);
                return;
            case 1:
                ((aa4) this.b).getClass();
                pib pibVar = (pib) this.c;
                udd.p("aa4", "close socket for host: %s", pibVar.f.toString());
                Socket socket = pibVar.d;
                if (socket != null) {
                    try {
                        socket.close();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                ((ExternalIdsResolver) this.b).lambda$resolveIds$0((List) this.c);
                return;
            case 3:
                l95 l95Var = (l95) this.b;
                l95Var.getClass();
                long jLongValue = ((Long) this.c).longValue();
                ((vqc) ((ece) l95Var.X.getValue()).b).getClass();
                if (jLongValue >= ((int) r0.o(PmsKey.f63maxfavoritestickersets, 100))) {
                    throw new FavoriteStickerSetController$FavoriteStickerSetsControllerException() { // from class: ru.ok.tamtam.stickersets.favorite.FavoriteStickerSetController$MaxFavoriteStickerSetsException
                    };
                }
                return;
            case 4:
                fa5 fa5Var = (fa5) this.b;
                fa5Var.getClass();
                long jLongValue2 = ((Long) this.c).longValue();
                ((vqc) ((xzc) fa5Var.f.get())).getClass();
                if (jLongValue2 >= ((int) r0.o(PmsKey.f64maxfavoritestickers, 100))) {
                    throw new FavoriteStickersController$FavoriteStickerControllerException() { // from class: ru.ok.tamtam.stickers.favorite.FavoriteStickersController$MaxFavoriteStickersException
                    };
                }
                return;
            case 5:
                FrgTamCropImage frgTamCropImage = (FrgTamCropImage) this.b;
                frgTamCropImage.F1.a.i((Bitmap) this.c, ((Uri) frgTamCropImage.Z.getParcelable("ru.ok.tamtam.extra.ADDITIONAL_RESULT_URI")).getPath(), frgTamCropImage.Z.getBoolean("ru.ok.tamtam.extra.SAVE_AS_PNG") ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG);
                return;
            case 6:
                kn8 kn8Var = (kn8) this.b;
                kn8Var.e.S0.r((oq6) this.c, kn8Var.c.b.w0);
                return;
            case 7:
                ((sw8) this.b).g.remove((mw8) this.c);
                return;
            case 8:
                i2c i2cVar = (i2c) this.b;
                i2cVar.getClass();
                long jN = ((tf3) this.c).n();
                di3 di3Var = i2cVar.b;
                di3Var.getClass();
                di3Var.c(jN, new f00(0L, 13));
                return;
            case 9:
                i2c i2cVar2 = (i2c) this.b;
                i2cVar2.getClass();
                i2cVar2.a.i0(((i22) this.c).a, 0L);
                return;
            case 10:
                ((aec) this.b).e.c((n07) this.c);
                return;
            case 11:
                r0d r0dVar = (r0d) this.b;
                r0dVar.r().d(r0dVar.b);
                to8 to8VarN = r0dVar.n();
                long j2 = r0dVar.c;
                vo8 vo8VarQ = to8VarN.q(j2);
                if (vo8VarQ != null) {
                    if (vo8VarQ.z0 == ls8.DELETED) {
                        return;
                    }
                    o10 o10VarA = vo8VarQ.a(j10.B0);
                    if (o10VarA != null) {
                        r0dVar.n().v(vo8VarQ.b, o10VarA.q, new sic(7, (dm7) this.c));
                        o1d.y(r0dVar.u());
                        r0dVar.t().c(new ove(vo8VarQ.x0, r0dVar.c, 0));
                        return;
                    }
                    udd.s(r0dVar.X, "onSuccess: WTF, no location attach in message", null);
                    to8 to8VarN2 = r0dVar.n();
                    to8VarN2.getClass();
                    List listSingletonList = Collections.singletonList(Long.valueOf(j2));
                    long j3 = vo8VarQ.x0;
                    to8VarN2.c(j3, listSingletonList);
                    r0dVar.t().c(new l89(j3, Collections.singletonList(Long.valueOf(j2)), null));
                    return;
                }
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                zsd zsdVar = (zsd) this.b;
                ((hz3) ((a04) zsdVar.c.get())).h.z(Collections.singletonList((osd) this.c));
                zsdVar.f();
                return;
            case 13:
                ((hz3) ((a04) ((zsd) this.b).c.get())).h.z((List) this.c);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                qm9 qm9Var = (qm9) ((szc) ((bce) this.b).i.getValue()).m.get();
                ((xzc) qm9Var.b.getValue()).getClass();
                rm9 rm9Var = (rm9) this.c;
                vr8 vr8Var = rm9Var.X;
                udd.p("qm9", "reactions, onNotifYouReacted, counters Count = %s", (vr8Var == null || (list = vr8Var.a) == null) ? null : Integer.valueOf(list.size()));
                bs8 bs8Var = (bs8) qm9Var.a.getValue();
                long j4 = rm9Var.c;
                long j5 = rm9Var.o;
                LinkedHashMap linkedHashMapC = ((zr8) bs8Var.d.getValue()).c(Collections.singletonMap(Long.valueOf(j5), rm9Var.X));
                i22 i22Var = (i22) ((aw2) ((bv2) bs8Var.b.getValue())).n(j4).a.getValue();
                if (i22Var == null) {
                    return;
                }
                to8 to8VarB = bs8Var.b();
                long j6 = i22Var.a;
                vo8 vo8VarJ = to8VarB.j(j6, j5);
                if (vo8VarJ == null) {
                    return;
                }
                if (vo8VarJ.z0 == ls8.DELETED) {
                    return;
                }
                bs8Var.b().h(linkedHashMapC);
                yr8 yr8Var = (yr8) linkedHashMapC.get(Long.valueOf(j5));
                yr8 yr8Var2 = vo8VarJ.W0;
                Set setA = bs8.a(yr8Var2, yr8Var);
                boolean z = !hhd.f((yr8) linkedHashMapC.get(Long.valueOf(j5)), yr8Var2);
                udd.p("bs8", "reactions, NOTIF_YOU_REACTED, reactionsDiff = %s", setA);
                bs8Var.d(Long.valueOf(j6), vo8VarJ, setA, z);
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                yl9 yl9Var = (yl9) ((szc) ((bce) this.b).i.getValue()).j.get();
                yl9Var.getClass();
                xl9 xl9Var = (xl9) this.c;
                em7 em7Var = xl9Var.X;
                dm7 dm7Var = em7Var.a;
                int i = am3.e;
                tx txVar = new tx(dm7Var);
                txVar.b = xl9Var.c;
                txVar.c = em7Var.b;
                txVar.o = xl9Var.o;
                if (((dm7) txVar.X) == null) {
                    txVar.X = dm7.Z;
                }
                new am3(txVar);
                k77 k77Var = yl9.b[0];
                ((di7) yl9Var.a.get()).getClass();
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                bce bceVar = (bce) this.b;
                ql9 ql9Var = (ql9) this.c;
                bceVar.getClass();
                if (ql9Var.c != null) {
                    di3 di3Var2 = (di3) bceVar.e.getValue();
                    di3Var2.getClass();
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, "ContactController", "onNotifContact, response = " + ql9Var.c, null);
                    }
                    di3Var2.u(Collections.singletonList(ql9Var.c));
                    ((nae) di3Var2.l.get()).f(Collections.singletonList(Long.valueOf(ql9Var.c.a)));
                    ((m07) bceVar.g.getValue()).a(Collections.singletonList(Long.valueOf(ql9Var.c.a)));
                    return;
                }
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ((pl9) ((szc) ((bce) this.b).i.getValue()).d.get()).b(((ol9) this.c).c, false);
                return;
            case 18:
                mm9 mm9Var = (mm9) ((szc) ((bce) this.b).i.getValue()).h.get();
                mm9Var.getClass();
                StringBuilder sb = new StringBuilder("onNotifMsgDelete: ");
                lm9 lm9Var = (lm9) this.c;
                sb.append(lm9Var);
                udd.n("mm9", sb.toString());
                j22 j22Var = lm9Var.c;
                if (j22Var == null) {
                    return;
                }
                nj4 nj4Var = mm9Var.b;
                ((t52) nj4Var.get()).c0(Collections.singletonList(j22Var));
                mm9Var.b(((t52) nj4Var.get()).y(j22Var.a), lm9Var.o, md4.REGULAR);
                return;
            case 19:
                vl9 vl9Var = (vl9) ((szc) ((bce) this.b).i.getValue()).l.get();
                i03 i03Var = ((j2b) vl9Var.a()).a;
                ul9 ul9Var = (ul9) this.c;
                i03Var.k("user.draftsLastSync", Long.valueOf(ul9Var.X));
                if (!((j2b) vl9Var.a()).b.s()) {
                    udd.q(vl9.e, "onDraftDiscard: Drafts sync disabled");
                    return;
                } else {
                    k77 k77Var2 = vl9.d[1];
                    ((ph4) vl9Var.b.get()).a(ul9Var.X, Long.valueOf(ul9Var.c), Long.valueOf(ul9Var.o));
                    return;
                }
            case 20:
                nl9 nl9Var = (nl9) ((szc) ((bce) this.b).i.getValue()).e.get();
                nl9Var.getClass();
                ml9 ml9Var = (ml9) this.c;
                j22 j22Var2 = ml9Var.c;
                udd.q("nl9", "onNotifChat, chat = " + j22Var2 + " created  = " + ez3.T(Long.valueOf(j22Var2.X)));
                try {
                    ((r59) nl9Var.e.get()).k(j22Var2);
                } catch (TamErrorException unused2) {
                }
                nj4 nj4Var2 = nl9Var.a;
                i22 i22VarY = ((t52) nj4Var2.get()).y(j22Var2.a);
                long j7 = j22Var2.X;
                if (i22VarY != null && j7 > 0) {
                    o62 o62Var = i22VarY.b;
                    if (j7 < o62Var.f) {
                        udd.s("nl9", wn6.k(hr1.k(j7, "New chat created ", " < old chat created "), o62Var.f, ". Ignore this notif chat"), null);
                        return;
                    }
                }
                if (i22VarY != null && ml9Var.c.b.equals("REMOVED")) {
                    ((t52) nj4Var2.get()).c0(Collections.singletonList(j22Var2));
                }
                int i2 = j22Var2.A0;
                if (i22VarY != null && i22VarY.b.f + 1 <= j7 && j22Var2.x0 == null && i2 == 0 && !ml9Var.c.b.equals("REMOVED")) {
                    ((t52) nj4Var2.get()).o(i22VarY.a, ml9Var.c.z0);
                    return;
                }
                boolean z2 = (i22VarY == null || j7 == i22VarY.b.f) ? false : true;
                zb9 zb9VarC0 = ((t52) nj4Var2.get()).c0(Collections.singletonList(j22Var2));
                if (!zb9VarC0.i() && z2 && j7 > 0) {
                    ((jz2) nl9Var.d.get()).a(zb9VarC0.g(), j7);
                }
                if (i2 > 0 && !zb9VarC0.i()) {
                    ((p7a) nl9Var.b.get()).d(zb9VarC0.g());
                }
                v72 v72Var = (v72) nl9Var.f.get();
                long j8 = ml9Var.c.a;
                b92 b92Var = (b92) v72Var;
                qod qodVar = b92Var.L0;
                if (qodVar != null) {
                    qodVar.cancel((CancellationException) null);
                }
                b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, new a92(b92Var, null), 2);
                mw2 mw2Var = new mw2(zb9VarC0);
                tt0 tt0Var = nl9Var.c;
                tt0Var.c(mw2Var);
                if (i22VarY == null || !ml9Var.c.b.equals("REMOVED")) {
                    return;
                }
                tt0Var.c(new w8c(i22VarY.a));
                return;
            case 21:
                bce bceVar2 = (bce) this.b;
                tm9 tm9Var = (tm9) this.c;
                iv6 iv6Var = (iv6) bceVar2.f.getValue();
                synchronized (iv6Var) {
                    try {
                        if (tm9Var.o == ((j2b) ((g2b) iv6Var.b.get())).a.s()) {
                            return;
                        }
                        ((r59) iv6Var.g.get()).r(tm9Var);
                        i22 i22VarY2 = ((t52) iv6Var.h.get()).y(tm9Var.c);
                        if (i22VarY2 != null) {
                            udd.q("iv6", "onNotif, chat.id = " + i22VarY2.a);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Map mapA = iv6Var.a(i22VarY2.a);
                            if (mapA == null) {
                                mapA = new ConcurrentHashMap();
                                iv6Var.k.put(Long.valueOf(i22VarY2.a), mapA);
                            }
                            mapA.put(Long.valueOf(tm9Var.o), new fl9(jCurrentTimeMillis, tm9Var.X));
                            ((ScheduledExecutorService) iv6Var.f.get()).schedule(new ox4(1, i22VarY2.a, tm9Var.o, iv6Var), 6000L, TimeUnit.MILLISECONDS);
                            iv6Var.b(i22VarY2.a);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 22:
                in3 in3Var = (in3) ((bce) this.b).h.getValue();
                in3Var.getClass();
                StringBuilder sb2 = new StringBuilder("onNotifContactSort: ");
                rl9 rl9Var = (rl9) this.c;
                sb2.append(rl9Var);
                udd.q("in3", sb2.toString());
                ArrayList arrayList = rl9Var.c;
                ArrayList arrayList2 = rl9Var.X;
                udd.p("in3", "onNotifContactSort, ids count = %d, phones count = $d", Integer.valueOf(arrayList2 != null ? arrayList2.size() : 0), Integer.valueOf(arrayList != null ? arrayList.size() : 0));
                t97 t97Var = in3Var.b;
                t97 t97Var2 = in3Var.a;
                t97 t97Var3 = in3Var.c;
                if (arrayList != null) {
                    in3Var.e = new ln1();
                    mg5 mg5Var = (mg5) ((bf5) t97Var3.getValue());
                    mg5Var.getClass();
                    if (lp.Q(new File(mg5Var.b(), "phonesSort"), in3Var.e)) {
                        ((j2b) ((g2b) t97Var2.getValue())).a.k("user.phonesSortLastSync", Long.valueOf(System.currentTimeMillis()));
                    } else {
                        udd.s("in3", "Failed to store phones sort", null);
                    }
                    ((tt0) t97Var.getValue()).c(new wt(10));
                    return;
                }
                if (rl9Var.X == null) {
                    udd.s("in3", "Wrong notif contact sort data", null);
                    return;
                }
                in3Var.d = new ln1();
                mg5 mg5Var2 = (mg5) ((bf5) t97Var3.getValue());
                mg5Var2.getClass();
                if (lp.Q(new File(mg5Var2.b(), "contactSort"), in3Var.d)) {
                    ((j2b) ((g2b) t97Var2.getValue())).a.k("user.contactSortLastSync", Long.valueOf(System.currentTimeMillis()));
                } else {
                    udd.s("in3", "Failed to store contact sort", null);
                }
                ((tt0) t97Var.getValue()).c(new wt(3));
                return;
            case 23:
                ll9 ll9Var = (ll9) ((szc) ((bce) this.b).i.getValue()).i.get();
                ll9Var.getClass();
                StringBuilder sb3 = new StringBuilder("onNotifCallbackAnswer: ");
                kl9 kl9Var = (kl9) this.c;
                sb3.append(kl9Var);
                udd.q(ll9.d, sb3.toString());
                k77 k77Var3 = ll9.c[0];
                i22 i22VarY3 = ((t52) ll9Var.b.get()).y(kl9Var.o);
                ll9Var.a.c(new on1(i22VarY3 != null ? i22VarY3.a : -1L, kl9Var.c));
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                a();
                return;
            case 25:
                am9 am9Var = (am9) ((szc) ((bce) this.b).i.getValue()).b.get();
                am9Var.getClass();
                StringBuilder sb4 = new StringBuilder("onNotifMark, response = ");
                zl9 zl9Var = (zl9) this.c;
                sb4.append(zl9Var);
                udd.q("am9", sb4.toString());
                t97 t97Var4 = am9Var.e;
                i22 i22VarY4 = ((t52) t97Var4.getValue()).y(zl9Var.c);
                if (i22VarY4 == null) {
                    udd.R("am9", null, "onNotifMark chat not found", Arrays.copyOf(new Object[0], 0));
                    return;
                }
                ((t52) t97Var4.getValue()).p0(i22VarY4.a, zl9Var.o, zl9Var.X, zl9Var.Y, true);
                luf lufVar = (luf) am9Var.b.getValue();
                long j9 = i22VarY4.a;
                lufVar.a(new p1d(j9));
                long j10 = zl9Var.o;
                long jS = ((j2b) am9Var.c).a.s();
                tt0 tt0Var2 = am9Var.d;
                if (j10 != jS) {
                    tt0Var2.c(new t42(j9));
                    return;
                }
                udd.I("am9", "onNotifMark, already read from another device or WEB", new Object[0]);
                t97 t97Var5 = am9Var.f;
                p7a p7aVar = (p7a) t97Var5.getValue();
                o62 o62Var2 = i22VarY4.b;
                p7aVar.f(o62Var2.a);
                if (i22VarY4.b0()) {
                    t52 t52Var = (t52) t97Var4.getValue();
                    List listSingletonList2 = Collections.singletonList(Long.valueOf(j9));
                    md4 md4Var = md4.REGULAR;
                    t52Var.getClass();
                    t52Var.f0("syncMessages", new g5(t52Var, md4Var, listSingletonList2, 15));
                }
                gy9 gy9Var = (gy9) ((pk) am9Var.a.getValue());
                long j11 = o62Var2.a;
                gy9Var.j(j11);
                tt0Var2.c(new mw2(Collections.singletonList(Long.valueOf(j9)), false));
                int i3 = zl9Var.Y;
                if (i3 == -1 || i3 == 0) {
                    ((p7a) t97Var5.getValue()).a(j11);
                    return;
                }
                return;
            case 26:
                w10 w10Var = (w10) ((szc) ((bce) this.b).i.getValue()).f.get();
                w10Var.getClass();
                il9 il9Var = (il9) this.c;
                if (il9Var.c == 0 && il9Var.o == 0 && il9Var.X == 0) {
                    udd.s("w10", "onNotifAttach bad response, empty videoId/audioId skipped", null);
                    return;
                }
                nj4 nj4Var3 = w10Var.a;
                to8 to8Var = (to8) nj4Var3.get();
                long j12 = il9Var.c;
                long j13 = il9Var.o;
                long j14 = il9Var.X;
                to8Var.getClass();
                s59 s59Var = bp8.b;
                ArrayList arrayListS = to8Var.s();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayListS.iterator();
                while (it.hasNext()) {
                    vo8 vo8Var = (vo8) it.next();
                    if (vo8Var.m()) {
                        Iterator it2 = ((List) vo8Var.D0.a).iterator();
                        while (it2.hasNext()) {
                            o10 o10Var = (o10) it2.next();
                            l00 l00Var = o10Var.e;
                            nj4 nj4Var4 = nj4Var3;
                            Iterator it3 = it2;
                            if ((l00Var != null && l00Var.a == j12) || (((n10Var = o10Var.d) != null && n10Var.a == j13) || ((v00Var = o10Var.j) != null && v00Var.a == j14))) {
                                arrayList3.add(vo8Var);
                            }
                            nj4Var3 = nj4Var4;
                            it2 = it3;
                        }
                    }
                    nj4Var3 = nj4Var3;
                }
                nj4 nj4Var5 = nj4Var3;
                if (arrayList3.isEmpty()) {
                    udd.s("w10", "onNotifAttach: failed to find message by videoId/audioId/fileId, skipped", null);
                    return;
                }
                boolean zP = r1g.p(il9Var.Y);
                tt0 tt0Var3 = w10Var.b;
                if (zP) {
                    udd.q("w10", "onNotifAttach: updateStatusesForMessages");
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        vo8 vo8Var2 = (vo8) it4.next();
                        Iterator it5 = ((List) vo8Var2.D0.a).iterator();
                        while (true) {
                            boolean zHasNext = it5.hasNext();
                            j = vo8Var2.b;
                            if (zHasNext) {
                                o10 o10Var2 = (o10) it5.next();
                                c10 c10Var = o10Var2.w;
                                c10 c10Var2 = c10.c;
                                if (c10Var != c10Var2) {
                                    boolean z3 = il9Var.c != 0 && o10Var2.a() && o10Var2.e.a == il9Var.c;
                                    boolean z4 = il9Var.o != 0 && o10Var2.i() && o10Var2.d.a == il9Var.o;
                                    boolean z5 = il9Var.X != 0 && o10Var2.c() && o10Var2.j.a == il9Var.X;
                                    String str = o10Var2.q;
                                    if (z3 || z4 || z5) {
                                        w10Var.d(j, str, c10Var2);
                                    } else if (o10Var2.w == c10.b && (o10Var2.i() || o10Var2.c() || o10Var2.a())) {
                                        w10Var.d(j, str, c10.a);
                                    }
                                }
                            }
                        }
                        tt0Var3.c(new ove(vo8Var2.x0, j, 0));
                    }
                } else {
                    udd.q("w10", "onNotifAttach: got error, mark message with ERROR status");
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        vo8 vo8Var3 = (vo8) it6.next();
                        ((to8) nj4Var5.get()).x(vo8Var3, bp8.w0);
                        tt0Var3.c(new ove(vo8Var3.x0, vo8Var3.b, 0));
                    }
                }
                o1d.y((luf) w10Var.c.get());
                return;
            case 27:
                bce bceVar3 = (bce) this.b;
                if (((j2b) bceVar3.a).a.E()) {
                    return;
                }
                em9 em9Var = (em9) ((szc) bceVar3.i.getValue()).c.get();
                em9Var.getClass();
                em9Var.a((cm9) this.c, md4.REGULAR);
                return;
            case 28:
                ((q2b) ((bce) this.b).m.getValue()).j((sm9) this.c);
                return;
            default:
                qm9 qm9Var2 = (qm9) ((szc) ((bce) this.b).i.getValue()).m.get();
                ((xzc) qm9Var2.b.getValue()).getClass();
                pm9 pm9Var = (pm9) this.c;
                udd.p("qm9", "reactions, onNotifReactionsChanged, %s", pm9Var);
                bs8 bs8Var2 = (bs8) qm9Var2.a.getValue();
                List<sr8> list2 = pm9Var.Y;
                ArrayList arrayList4 = new ArrayList(q23.H(list2, 10));
                for (sr8 sr8Var : list2) {
                    arrayList4.add(new xr8(((zr8) qm9Var2.c.getValue()).d(sr8Var.a), sr8Var.b));
                }
                i22 i22Var2 = (i22) ((aw2) ((bv2) bs8Var2.b.getValue())).n(pm9Var.c).a.getValue();
                if (i22Var2 == null) {
                    return;
                }
                to8 to8VarB2 = bs8Var2.b();
                long j15 = i22Var2.a;
                long j16 = pm9Var.o;
                vo8 vo8VarJ2 = to8VarB2.j(j15, j16);
                if (vo8VarJ2 == null) {
                    return;
                }
                if (vo8VarJ2.z0 == ls8.DELETED) {
                    return;
                }
                yr8 yr8Var3 = vo8VarJ2.W0;
                yr8 yr8Var4 = new yr8(arrayList4, pm9Var.X, yr8Var3 != null ? yr8Var3.c : null);
                Set setA2 = bs8.a(yr8Var3, yr8Var4);
                boolean z6 = !hhd.f(yr8Var4, yr8Var3);
                udd.p("bs8", "reactions, NOTIF_REACTIONS_CHANGED, reactionsDiff = %s", setA2);
                bs8Var2.b().h(Collections.singletonMap(Long.valueOf(j16), yr8Var4));
                bs8Var2.d(Long.valueOf(j15), vo8VarJ2, setA2, z6);
                bs8Var2.g(Long.valueOf(j15), vo8VarJ2, setA2, true);
                return;
        }
    }
}
