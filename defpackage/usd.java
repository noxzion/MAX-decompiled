package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes2.dex */
public final /* synthetic */ class usd implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zsd b;

    public /* synthetic */ usd(zsd zsdVar, int i) {
        this.a = i;
        this.b = zsdVar;
    }

    @Override // defpackage.j6
    public final void run() throws Throwable {
        pec pecVar;
        int i;
        String string;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        switch (this.a) {
            case 0:
                this.b.f();
                return;
            default:
                zsd zsdVar = this.b;
                zud zudVar = (zud) ((r7e) ((hz3) ((a04) zsdVar.c.get())).h.b).getValue();
                zudVar.getClass();
                pec pecVarA = pec.a(0, "SELECT * FROM stickers");
                aec aecVar = zudVar.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "sticker_id");
                    int iO3 = gp0.o(cursorO, "width");
                    int iO4 = gp0.o(cursorO, "height");
                    int iO5 = gp0.o(cursorO, "url");
                    int iO6 = gp0.o(cursorO, "update_time");
                    int iO7 = gp0.o(cursorO, "mp4_url");
                    int iO8 = gp0.o(cursorO, "first_url");
                    int iO9 = gp0.o(cursorO, "preview_url");
                    int iO10 = gp0.o(cursorO, "tags");
                    int iO11 = gp0.o(cursorO, "sticker_type");
                    int iO12 = gp0.o(cursorO, "set_id");
                    int iO13 = gp0.o(cursorO, "lottie_url");
                    pecVar = pecVarA;
                    try {
                        int iO14 = gp0.o(cursorO, MediaStreamTrack.AUDIO_TRACK_KIND);
                        int iO15 = gp0.o(cursorO, "author_type");
                        int iO16 = gp0.o(cursorO, "video_url");
                        int i6 = iO13;
                        ArrayList arrayList = new ArrayList(cursorO.getCount());
                        while (true) {
                            ArrayList arrayList2 = arrayList;
                            if (!cursorO.moveToNext()) {
                                cursorO.close();
                                pecVar.m();
                                ArrayList arrayList3 = new ArrayList(q23.H(arrayList2, 10));
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    ftd ftdVar = (ftd) it.next();
                                    ctd ctdVar = new ctd();
                                    ctdVar.a = ftdVar.a;
                                    ctdVar.b = ftdVar.b;
                                    ctdVar.c = ftdVar.c;
                                    ctdVar.d = ftdVar.d;
                                    ctdVar.e = ftdVar.e;
                                    ctdVar.f = ftdVar.f;
                                    ctdVar.g = ftdVar.g;
                                    ctdVar.h = ftdVar.h;
                                    ctdVar.i = ftdVar.i;
                                    ctdVar.j = ftdVar.j;
                                    ctdVar.k = ftdVar.k;
                                    ctdVar.l = ftdVar.l;
                                    ctdVar.m = ftdVar.m;
                                    ctdVar.n = ftdVar.n;
                                    ctdVar.o = ftdVar.o;
                                    ctdVar.p = ftdVar.p;
                                    arrayList3.add(new dtd(ctdVar));
                                }
                                Iterator it2 = arrayList3.iterator();
                                while (it2.hasNext()) {
                                    dtd dtdVar = (dtd) it2.next();
                                    h10 h10Var = new h10();
                                    h10Var.a = dtdVar.c;
                                    h10Var.b = dtdVar.o;
                                    h10Var.c = dtdVar.X;
                                    h10Var.d = dtdVar.Y;
                                    h10Var.e = dtdVar.Z;
                                    h10Var.f = dtdVar.w0;
                                    h10Var.g = dtdVar.x0;
                                    h10Var.h = dtdVar.y0;
                                    h10Var.i = dtdVar.z0;
                                    h10Var.j = dtdVar.A0;
                                    h10Var.k = dtdVar.B0;
                                    h10Var.l = dtdVar.C0;
                                    h10Var.m = dtdVar.D0;
                                    h10Var.n = dtdVar.E0;
                                    h10Var.o = dtdVar.F0;
                                    osd osdVarB = h10Var.b();
                                    zsdVar.a.put(Long.valueOf(osdVarB.a), osdVarB);
                                }
                                ConcurrentHashMap concurrentHashMap = zsdVar.b;
                                synchronized (zsdVar) {
                                    try {
                                        Object objY = lp.y(((mg5) ((bf5) zsdVar.e.get())).p());
                                        if (objY != null) {
                                            Map map = (Map) objY;
                                            if (!map.isEmpty()) {
                                                concurrentHashMap.putAll(map);
                                            }
                                        }
                                    } catch (Exception e) {
                                        udd.o("zsd", "Failed to load initial showcase", e);
                                        ((j2b) zsdVar.d).a.k("user.stickersLastSync", 0L);
                                    }
                                }
                                zsdVar.l.c(zsdVar.b.values());
                                return;
                            }
                            long j = cursorO.getLong(iO);
                            long j2 = cursorO.getLong(iO2);
                            int i7 = cursorO.getInt(iO3);
                            int i8 = cursorO.getInt(iO4);
                            String string2 = cursorO.isNull(iO5) ? null : cursorO.getString(iO5);
                            long j3 = cursorO.getLong(iO6);
                            String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                            String string4 = cursorO.isNull(iO8) ? null : cursorO.getString(iO8);
                            String string5 = cursorO.isNull(iO9) ? null : cursorO.getString(iO9);
                            int i9 = iO;
                            int i10 = iO2;
                            List listQ0 = h0e.q0(cursorO.isNull(iO10) ? null : cursorO.getString(iO10), new String[]{","}, false, 6);
                            int i11 = cursorO.getInt(iO11);
                            if (i11 != 0) {
                                if (i11 == 10) {
                                    i5 = 2;
                                } else if (i11 == 20) {
                                    i = 3;
                                } else {
                                    if (i11 != 40) {
                                        throw new IllegalArgumentException("No such value " + i11 + " for StickerType");
                                    }
                                    i5 = 4;
                                }
                                i = i5;
                            } else {
                                i = 1;
                            }
                            long j4 = cursorO.getLong(iO12);
                            int i12 = i6;
                            if (cursorO.isNull(i12)) {
                                i2 = iO14;
                                string = null;
                            } else {
                                string = cursorO.getString(i12);
                                i2 = iO14;
                            }
                            if (cursorO.getInt(i2) != 0) {
                                i3 = iO12;
                                i6 = i12;
                                i4 = iO15;
                                z = true;
                            } else {
                                i3 = iO12;
                                i6 = i12;
                                i4 = iO15;
                                z = false;
                            }
                            int i13 = cursorO.getInt(i4);
                            iO15 = i4;
                            int[] iArrW = hr1.w(3);
                            int i14 = iO11;
                            int length = iArrW.length;
                            int i15 = i2;
                            int i16 = 0;
                            while (i16 < length) {
                                int i17 = iArrW[i16];
                                int[] iArr = iArrW;
                                if (c3d.b(i17) == i13) {
                                    int i18 = iO16;
                                    arrayList2.add(new ftd(j, j2, i7, i8, string2, j3, string3, string4, string5, listQ0, i, j4, string, z, i17, cursorO.isNull(i18) ? null : cursorO.getString(i18)));
                                    arrayList = arrayList2;
                                    iO16 = i18;
                                    iO11 = i14;
                                    iO12 = i3;
                                    iO = i9;
                                    iO2 = i10;
                                    iO14 = i15;
                                } else {
                                    i16++;
                                    iO16 = iO16;
                                    listQ0 = listQ0;
                                    iArrW = iArr;
                                }
                            }
                            Locale locale = Locale.ENGLISH;
                            throw new IllegalArgumentException("No such value " + i13 + " for StickerAuthorType");
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursorO.close();
                        pecVar.m();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    pecVar = pecVarA;
                }
        }
    }
}
