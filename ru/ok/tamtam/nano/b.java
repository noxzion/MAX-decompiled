package ru.ok.tamtam.nano;

import defpackage.a10;
import defpackage.b62;
import defpackage.dm7;
import defpackage.fu0;
import defpackage.h62;
import defpackage.hr1;
import defpackage.hu0;
import defpackage.jj7;
import defpackage.kk9;
import defpackage.p10;
import defpackage.r1g;
import defpackage.s9c;
import defpackage.u9c;
import defpackage.udd;
import defpackage.uw6;
import defpackage.v9c;
import defpackage.vt0;
import defpackage.vw6;
import defpackage.w52;
import defpackage.x52;
import defpackage.xy6;
import defpackage.y00;
import defpackage.yt0;
import defpackage.z00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public abstract class b {
    public static final byte[] a = new byte[0];

    static {
        xy6.d = new kk9();
    }

    public static HashMap a(Map map) {
        HashMap map2 = new HashMap(map.size());
        for (Long l : map.keySet()) {
            Protos.Chat.AdminParticipant adminParticipant = (Protos.Chat.AdminParticipant) map.get(l);
            w52 w52Var = new w52();
            w52Var.b = adminParticipant.id;
            w52Var.a = adminParticipant.permissions;
            w52Var.c = adminParticipant.inviterId;
            w52Var.d = adminParticipant.alias;
            map2.put(l, new x52(w52Var));
        }
        return map2;
    }

    public static int b(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i != 4) {
            return i != 5 ? 1 : 6;
        }
        return 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.o10 c(ru.ok.tamtam.nano.Protos.Attaches.Attach r26) {
        /*
            Method dump skipped, instructions count: 1326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.nano.b.c(ru.ok.tamtam.nano.Protos$Attaches$Attach):o10");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ru.ok.tamtam.nano.Protos.Attaches.Attach d(defpackage.o10 r15) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tamtam.nano.b.d(o10):ru.ok.tamtam.nano.Protos$Attaches$Attach");
    }

    public static jj7 e(Protos.Attaches attaches) {
        Protos.Attaches.Attach.InlineKeyboard inlineKeyboard;
        p10 p10Var = new p10();
        Protos.Attaches.Attach.InlineKeyboard inlineKeyboard2 = attaches.keyboard;
        if (inlineKeyboard2 != null) {
            p10Var.b = k(inlineKeyboard2);
        }
        Protos.Attaches.Attach.ReplyKeyboard replyKeyboard = attaches.replyKeyboard;
        if (replyKeyboard != null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                Protos.Attaches.Attach.ReplyButtons[] replyButtonsArr = replyKeyboard.buttons;
                if (i >= replyButtonsArr.length) {
                    break;
                }
                Protos.Attaches.Attach.ReplyButtons replyButtons = replyButtonsArr[i];
                if (replyButtons != null) {
                    arrayList.add(new u9c());
                    int i2 = 0;
                    while (true) {
                        Protos.Attaches.Attach.ReplyButton[] replyButtonArr = replyButtons.replyButton;
                        if (i2 < replyButtonArr.length) {
                            Protos.Attaches.Attach.ReplyButton replyButton = replyButtonArr[i2];
                            if (replyButton != null) {
                                u9c u9cVar = (u9c) arrayList.get(i);
                                int i3 = replyButton.type;
                                int i4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? 5 : 4 : 3 : 2 : 1;
                                int i5 = replyButton.intent;
                                int i6 = i5 != 0 ? i5 != 1 ? i5 != 2 ? 4 : 3 : 2 : 1;
                                Protos.Attaches.Attach.Photo photo = replyButton.image;
                                u9cVar.add(new s9c(i4, i6, replyButton.text, photo != null ? m(photo) : null, replyButton.outgoingMessageId));
                            }
                            i2++;
                        }
                    }
                }
                i++;
            }
            p10Var.c = new v9c(arrayList, replyKeyboard.defaultInputDisabled);
        }
        for (Protos.Attaches.Attach attach : attaches.attach) {
            if (p10Var.b != null || (inlineKeyboard = attach.inlineKeyboard) == null) {
                p10Var.a(c(attach));
            } else {
                p10Var.b = k(inlineKeyboard);
            }
        }
        return p10Var.c();
    }

    public static Protos.Attaches f(jj7 jj7Var) {
        String str;
        int i;
        Protos.Attaches attaches = new Protos.Attaches();
        int size = ((List) jj7Var.a).size();
        Protos.Attaches.Attach[] attachArr = new Protos.Attaches.Attach[size];
        for (int i2 = 0; i2 < size; i2++) {
            attachArr[i2] = d(jj7Var.u(i2));
        }
        attaches.attach = attachArr;
        String str2 = "";
        vw6 vw6Var = (vw6) jj7Var.b;
        if (vw6Var != null) {
            Protos.Attaches.Attach.InlineKeyboard inlineKeyboard = new Protos.Attaches.Attach.InlineKeyboard();
            ArrayList arrayList = new ArrayList();
            for (List<yt0> list : vw6Var.a) {
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(arrayList2);
                for (yt0 yt0Var : list) {
                    Protos.Attaches.Attach.Button button = new Protos.Attaches.Attach.Button();
                    int iT = hr1.t(yt0Var.c);
                    button.intent = iT != 0 ? iT != 1 ? iT != 2 ? 3 : 2 : 1 : 0;
                    switch (yt0Var.b) {
                        case CALLBACK:
                            i = 0;
                            break;
                        case LINK:
                            i = 1;
                            break;
                        case REQUEST_CONTACT:
                            i = 2;
                            break;
                        case REQUEST_GEO_LOCATION:
                            i = 3;
                            break;
                        case CHAT:
                            i = 5;
                            break;
                        case OPEN_APP:
                            i = 7;
                            break;
                        case MESSAGE:
                            i = 6;
                            break;
                        default:
                            i = 4;
                            break;
                    }
                    button.type = i;
                    String str3 = yt0Var.a;
                    if (str3 == null) {
                        str3 = str2;
                    }
                    button.title = str3;
                    String str4 = yt0Var.o;
                    if (str4 == null) {
                        str4 = str2;
                    }
                    button.url = str4;
                    String str5 = yt0Var.X;
                    if (str5 == null) {
                        str5 = str2;
                    }
                    button.payload = str5;
                    button.showLoading = yt0Var.w0;
                    button.quickLocation = yt0Var.Y;
                    button.contactId = yt0Var.Z;
                    arrayList2.add(button);
                    str2 = str2;
                }
            }
            str = str2;
            Protos.Attaches.Attach.Buttons[] buttonsArr = new Protos.Attaches.Attach.Buttons[arrayList.size()];
            Protos.Attaches.Attach.Button[] buttonArr = new Protos.Attaches.Attach.Button[0];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Protos.Attaches.Attach.Buttons buttons = new Protos.Attaches.Attach.Buttons();
                buttons.button = (Protos.Attaches.Attach.Button[]) ((List) arrayList.get(i3)).toArray(buttonArr);
                buttonsArr[i3] = buttons;
            }
            inlineKeyboard.buttons = buttonsArr;
            String str6 = vw6Var.b;
            if (str6 == null) {
                str6 = str;
            }
            inlineKeyboard.callbackId = str6;
            attaches.keyboard = inlineKeyboard;
        } else {
            str = "";
        }
        v9c v9cVar = (v9c) jj7Var.c;
        if (v9cVar != null) {
            Protos.Attaches.Attach.ReplyKeyboard replyKeyboard = new Protos.Attaches.Attach.ReplyKeyboard();
            ArrayList arrayList3 = new ArrayList();
            for (List<s9c> list2 : v9cVar.a) {
                ArrayList arrayList4 = new ArrayList();
                arrayList3.add(arrayList4);
                for (s9c s9cVar : list2) {
                    Protos.Attaches.Attach.ReplyButton replyButton = new Protos.Attaches.Attach.ReplyButton();
                    int iT2 = hr1.t(s9cVar.b);
                    replyButton.intent = iT2 != 0 ? iT2 != 1 ? iT2 != 2 ? 3 : 2 : 1 : 0;
                    int iT3 = hr1.t(s9cVar.a);
                    replyButton.type = iT3 != 0 ? iT3 != 1 ? iT3 != 2 ? 3 : 2 : 1 : 0;
                    String str7 = s9cVar.c;
                    if (str7 == null) {
                        str7 = str;
                    }
                    replyButton.text = str7;
                    replyButton.outgoingMessageId = s9cVar.e;
                    a10 a10Var = s9cVar.d;
                    if (a10Var != null) {
                        replyButton.image = n(a10Var);
                    }
                    arrayList4.add(replyButton);
                }
            }
            Protos.Attaches.Attach.ReplyButtons[] replyButtonsArr = new Protos.Attaches.Attach.ReplyButtons[arrayList3.size()];
            Protos.Attaches.Attach.ReplyButton[] replyButtonArr = new Protos.Attaches.Attach.ReplyButton[0];
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                Protos.Attaches.Attach.ReplyButtons replyButtons = new Protos.Attaches.Attach.ReplyButtons();
                replyButtons.replyButton = (Protos.Attaches.Attach.ReplyButton[]) ((List) arrayList3.get(i4)).toArray(replyButtonArr);
                replyButtonsArr[i4] = replyButtons;
            }
            replyKeyboard.buttons = replyButtonsArr;
            replyKeyboard.defaultInputDisabled = v9cVar.b;
            attaches.replyKeyboard = replyKeyboard;
        }
        return attaches;
    }

    public static b62 g(Protos.Chat.ChatMedia chatMedia) {
        int i = chatMedia.totalCount;
        long j = chatMedia.firstMessageId;
        long j2 = chatMedia.lastMessageId;
        Protos.Chat.Chunk chunk = chatMedia.chunk;
        ArrayList arrayList = null;
        h62 h62VarI = chunk != null ? i(chunk) : null;
        Protos.Chat.Chunk[] chunkArr = chatMedia.chunks;
        if (chunkArr != null && chunkArr.length > 0) {
            for (Protos.Chat.Chunk chunk2 : chunkArr) {
                h62 h62VarI2 = i(chunk2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(h62VarI2);
            }
        }
        return new b62(h62VarI, i, j, j2, arrayList == null ? Collections.emptyList() : arrayList);
    }

    public static Protos.Chat.ChatMedia h(b62 b62Var) {
        Protos.Chat.ChatMedia chatMedia = new Protos.Chat.ChatMedia();
        chatMedia.firstMessageId = b62Var.c;
        chatMedia.lastMessageId = b62Var.d;
        chatMedia.totalCount = b62Var.b;
        h62 h62Var = b62Var.a;
        if (h62Var != null) {
            chatMedia.chunk = j(h62Var);
        }
        List list = b62Var.e;
        if (list.size() > 0) {
            chatMedia.chunks = new Protos.Chat.Chunk[list.size()];
            for (int i = 0; i < list.size(); i++) {
                chatMedia.chunks[i] = j((h62) list.get(i));
            }
        }
        return chatMedia;
    }

    public static h62 i(Protos.Chat.Chunk chunk) {
        long j = chunk.startTime;
        if (j == -1) {
            udd.S("Chunk.Builder", "", new IllegalStateException("start time is -1"));
        }
        long j2 = chunk.endTime;
        if (j2 == -1) {
            udd.S("Chunk.Builder", "", new IllegalStateException("end time is -1"));
        }
        return new h62(j, j2);
    }

    public static Protos.Chat.Chunk j(h62 h62Var) {
        Protos.Chat.Chunk chunk = new Protos.Chat.Chunk();
        chunk.startTime = h62Var.a;
        chunk.endTime = h62Var.b;
        return chunk;
    }

    public static vw6 k(Protos.Attaches.Attach.InlineKeyboard inlineKeyboard) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            Protos.Attaches.Attach.Buttons[] buttonsArr = inlineKeyboard.buttons;
            if (i >= buttonsArr.length) {
                int i2 = vw6.c;
                uw6 uw6Var = new uw6();
                uw6Var.a = arrayList;
                uw6Var.b = inlineKeyboard.callbackId;
                return new vw6(uw6Var);
            }
            Protos.Attaches.Attach.Buttons buttons = buttonsArr[i];
            arrayList.add(new fu0());
            int i3 = 0;
            while (true) {
                Protos.Attaches.Attach.Button[] buttonArr = buttons.button;
                if (i3 < buttonArr.length) {
                    Protos.Attaches.Attach.Button button = buttonArr[i3];
                    fu0 fu0Var = (fu0) arrayList.get(i);
                    int i4 = button.type;
                    int i5 = 3;
                    hu0 hu0Var = i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 5 ? i4 != 6 ? i4 != 7 ? hu0.UNKNOWN : hu0.OPEN_APP : hu0.MESSAGE : hu0.CHAT : hu0.REQUEST_GEO_LOCATION : hu0.REQUEST_CONTACT : hu0.LINK : hu0.CALLBACK;
                    int i6 = button.intent;
                    if (i6 == 0) {
                        i5 = 1;
                    } else if (i6 == 1) {
                        i5 = 2;
                    } else if (i6 != 2) {
                        i5 = 4;
                    }
                    String str = button.title;
                    String str2 = button.url;
                    String str3 = button.payload;
                    boolean z = button.quickLocation;
                    long j = button.contactId;
                    boolean z2 = button.showLoading;
                    vt0 vt0Var = new vt0(str, hu0Var, i5);
                    vt0Var.d = str2;
                    vt0Var.e = str3;
                    vt0Var.h = j;
                    vt0Var.f = z;
                    vt0Var.g = z2;
                    fu0Var.add(new yt0(vt0Var));
                    i3++;
                    i = i;
                }
            }
            i++;
        }
    }

    public static Protos.Attaches.LocationInfo l(y00 y00Var) {
        Protos.Attaches.LocationInfo locationInfo = new Protos.Attaches.LocationInfo();
        dm7 dm7Var = y00Var.a;
        locationInfo.latitude = dm7Var.a;
        locationInfo.longitude = dm7Var.b;
        locationInfo.altitude = dm7Var.c;
        locationInfo.accuracy = dm7Var.o;
        locationInfo.bearing = dm7Var.X;
        locationInfo.speed = dm7Var.Y;
        locationInfo.time = y00Var.b;
        return locationInfo;
    }

    public static a10 m(Protos.Attaches.Attach.Photo photo) {
        a10 a10Var = a10.A0;
        z00 z00Var = new z00();
        z00Var.a = photo.baseUrl;
        z00Var.b = photo.photoUrl;
        z00Var.c = photo.width;
        z00Var.d = photo.height;
        z00Var.e = photo.gif;
        z00Var.f = photo.previewData;
        z00Var.g = photo.photoToken;
        z00Var.h = photo.photoId;
        z00Var.i = photo.mp4Url;
        z00Var.k = r1g.p(photo.previewUrl) ? null : photo.previewUrl;
        z00Var.j = photo.externalGifId;
        return z00Var.a();
    }

    public static Protos.Attaches.Attach.Photo n(a10 a10Var) {
        Protos.Attaches.Attach.Photo photo = new Protos.Attaches.Attach.Photo();
        String str = a10Var.a;
        if (str == null) {
            str = "";
        }
        photo.baseUrl = str;
        String str2 = a10Var.b;
        if (str2 == null) {
            str2 = "";
        }
        photo.photoUrl = str2;
        photo.width = a10Var.c;
        photo.height = a10Var.o;
        photo.gif = a10Var.X;
        byte[] bArr = a10Var.Y;
        if (bArr != null) {
            photo.previewData = bArr;
        }
        String str3 = a10Var.z0;
        if (str3 == null) {
            str3 = "";
        }
        photo.previewUrl = str3;
        String str4 = a10Var.Z;
        if (str4 == null) {
            str4 = "";
        }
        photo.photoToken = str4;
        photo.photoId = a10Var.w0;
        String str5 = a10Var.x0;
        if (str5 == null) {
            str5 = "";
        }
        photo.mp4Url = str5;
        String str6 = a10Var.y0;
        photo.externalGifId = str6 != null ? str6 : "";
        return photo;
    }

    public static int o(int i) {
        int iT = hr1.t(i);
        int i2 = 1;
        if (iT != 1) {
            i2 = 2;
            if (iT != 2) {
                i2 = 3;
                if (iT != 3) {
                    i2 = 4;
                    if (iT != 4) {
                        i2 = 5;
                        if (iT != 5) {
                            return 0;
                        }
                    }
                }
            }
        }
        return i2;
    }
}
