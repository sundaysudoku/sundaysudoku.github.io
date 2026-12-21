package com.sundaysudoku.ahoj

/** Writes the Android course as content.json for the web app. See README.md. */
fun j(s:String):String="\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n")+"\""
fun j(l:List<String>)=l.joinToString(",","[","]"){j(it)}
fun o(vararg p:Pair<String,String?>)=p.filter{it.second!=null}.joinToString(",","{","}"){j(it.first)+":"+it.second}
fun ex(e:Exercise):String=when(e){
 is Info->o("t" to j("info"),"title" to j(e.title),"body" to j(e.body))
 is Quiz->o("t" to j("quiz"),"instruction" to j(e.instruction),"prompt" to j(e.prompt),"options" to j(e.options),"answer" to j(e.answer),"passage" to e.passage?.let{j(it)},"audio" to e.audio?.let{j(it)})
 is Gap->o("t" to j("gap"),"instruction" to j(e.instruction),"prompt" to j(e.prompt),"accepted" to j(e.accepted),"audio" to e.audio?.let{j(it)})
 is Build->o("t" to j("build"),"sk" to j(e.item.sk),"vi" to j(e.item.vi))
 is Speak->o("t" to j("speak"),"sk" to j(e.sk),"vi" to j(e.vi))
 is Open->o("t" to j("open"),"kind" to j(e.kind.name.lowercase()),"prompt" to j(e.prompt),"model" to j(e.model),"checklist" to j(e.checklist),"words" to e.words?.let{"[${it.first},${it.last}]"},"points" to e.points.toString())
 else->error("$e")}
fun arr(l:List<String>)=l.joinToString(",\n","[","]")
fun main(){
 val units=Course.units.map{u->o("id" to j(u.id),"title" to j(u.title),"tip" to j(u.tip),"emoji" to j(u.emoji),
  "lessons" to arr(u.lessons.map{l->o("id" to j(l.id),"title" to j(l.title),"skill" to j("vocab"),"items" to arr(l.items.map{o("sk" to j(it.sk),"vi" to j(it.vi),"sentence" to if(it.sentence)"true" else null)}))}+
   u.skills.map{l->o("id" to j(l.id),"title" to j(l.title),"skill" to j(l.skill.name.lowercase()),"tasks" to arr(l.tasks.map(::ex)))}))}
 val exam=MockExam.exercises.zip(MockExam.sections).map{(e,s)->o("section" to j(s),"task" to ex(e))}
 java.io.File("content.json").writeText("{\"units\":"+arr(units)+",\n\"exam\":"+arr(exam)+"}")
}
