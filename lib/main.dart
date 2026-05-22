import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Text Input App',
      theme: ThemeData(primarySwatch: Colors.blue),
      home: const HomePage(),
    );
  }
}

class HomePage extends StatefulWidget {
  const HomePage({super.key});

  @override
  State<HomePage> createState() => _HomePageState();
}

class _HomePageState extends State<HomePage> {
  static const _channel = MethodChannel('com.example.flutter_text_input/native');

  final TextEditingController _controller = TextEditingController();
  String _display = '';

  @override
  void dispose() {
    _controller.dispose();
    super.dispose();
  }

  void _submit() {
    setState(() {
      _display = _controller.text;
    });
  }

  Future<void> _getFromAnother() async {
    debugPrint('[GetFromAnother] STEP 1 (dart): button tapped, '
        'invoking MethodChannel method "launchCalculator"');
    try {
      final String result = await _channel.invokeMethod('launchCalculator');
      debugPrint('[GetFromAnother] STEP 8 (dart): received result from native = "$result"');
      setState(() {
        _display = result;
      });
    } on PlatformException catch (e) {
      debugPrint('[GetFromAnother] STEP 8 (dart): PlatformException '
          'code=${e.code} message=${e.message}');
      setState(() {
        _display = 'Error: ${e.message}';
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Text Input App')),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            TextField(
              controller: _controller,
              decoration: const InputDecoration(
                labelText: 'Enter text',
                border: OutlineInputBorder(),
              ),
              onSubmitted: (_) => _submit(),
            ),
            const SizedBox(height: 12),
            Wrap(
              spacing: 12,
              runSpacing: 8,
              children: [
                ElevatedButton(
                  onPressed: _submit,
                  child: const Text('Submit'),
                ),
                ElevatedButton(
                  onPressed: () {
                    _controller.clear();
                    setState(() {
                      _display = '';
                    });
                  },
                  child: const Text('Clear'),
                ),
                ElevatedButton(
                  onPressed: _getFromAnother,
                  child: const Text('Get From Another'),
                ),
                ElevatedButton(
                  onPressed: () {
                    Navigator.of(context).push(
                      MaterialPageRoute(
                        builder: (_) => const ListActivityPage(),
                      ),
                    );
                  },
                  child: const Text('List Activity'),
                ),
              ],
            ),
            const SizedBox(height: 24),
            const Text('You entered:', style: TextStyle(fontWeight: FontWeight.bold)),
            const SizedBox(height: 8),
            Text(_display),
          ],
        ),
      ),
    );
  }
}

class ListActivityPage extends StatelessWidget {
  const ListActivityPage({super.key});

  static const List<Map<String, String>> _items = [
    {'title': 'Apple', 'subtitle': 'A sweet red fruit'},
    {'title': 'Banana', 'subtitle': 'A long yellow fruit'},
    {'title': 'Cherry', 'subtitle': 'A small round fruit'},
    {'title': 'Date', 'subtitle': 'A sweet brown fruit'},
    {'title': 'Elderberry', 'subtitle': 'A dark purple berry'},
    {'title': 'Fig', 'subtitle': 'A soft sweet fruit'},
    {'title': 'Grape', 'subtitle': 'A small juicy fruit'},
    {'title': 'Honeydew', 'subtitle': 'A pale green melon'},
    {'title': 'Kiwi', 'subtitle': 'A fuzzy brown fruit'},
    {'title': 'Lemon', 'subtitle': 'A sour yellow citrus'},
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('List Activity'),
        leading: IconButton(
          icon: const Icon(Icons.arrow_back),
          tooltip: 'Back',
          onPressed: () => Navigator.of(context).pop(),
        ),
      ),
      body: ListView.separated(
        itemCount: _items.length,
        separatorBuilder: (_, _) => const Divider(height: 1),
        itemBuilder: (context, index) {
          final item = _items[index];
          return ListTile(
            leading: CircleAvatar(child: Text('${index + 1}')),
            title: Text(item['title']!),
            subtitle: Text(item['subtitle']!),
          );
        },
      ),
    );
  }
}
