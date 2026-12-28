import Foundation
struct Verse:Codable,Hashable{let surah:Int;let ayah:Int;let arabic:String;let german:String}
private struct Part:Codable{let verses:[Verse]}
struct VerseStore{let verses:[Verse];init(bundle:Bundle = .main){let urls=bundle.urls(forResourcesWithExtension:"json",subdirectory:nil)?.filter{$0.lastPathComponent.hasPrefix("quran-part-")}.sorted{$0.lastPathComponent<$1.lastPathComponent} ?? [];self.verses=urls.flatMap{u in (try?JSONDecoder().decode(Part.self,from:Data(contentsOf:u)).verses) ?? []}}
 func daily(for date:Date = .now)->Verse{guard !verses.isEmpty else{return Verse(surah:24,ayah:35,arabic:"اللَّهُ نُورُ السَّمَاوَاتِ وَالْأَرْضِ",german:"Allah ist das Licht der Himmel und der Erde.")};let k=ISO8601DateFormatter();k.formatOptions=[.withFullDate];let s=k.string(from:date);let h=s.utf8.reduce(UInt64(1469598103934665603)){($0 ^ UInt64($1)) &* 1099511628211};return verses[Int(h%UInt64(verses.count))]}
 func reference(_ v:Verse)->String{let n=[1:"Al-Fatiha",2:"Al-Baqara",3:"Al-Imran",24:"An-Nur",39:"Az-Zumar",40:"Ghafir",57:"Al-Hadid",65:"At-Talaq",112:"Al-Ikhlas",113:"Al-Falaq",114:"An-Nas"];return "\(n[v.surah] ?? "Sure \(v.surah)") \(v.surah):\(v.ayah)"}}
